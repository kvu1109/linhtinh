package com.auction.model.entity;

import com.auction.model.enums.AuctionStatus;
import com.auction.observer.BidObserver;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class Auction extends Entity {

    private Item item;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private AuctionStatus status;
    private BidTransaction currentHighestBid;
    private final List<BidTransaction> bidHistory = new ArrayList<>();
    private final List<BidObserver> observers = new ArrayList<>();

    private final ReentrantLock bidLock = new ReentrantLock();

    public Auction(Item item, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = generateId();
        this.item = item;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = AuctionStatus.OPEN;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        // Khởi tạo currentPrice của item bằng startingPrice
        item.setCurrentPrice(item.getStartingPrice());
    }

    // ==================== OBSERVER ====================
    public void attach(BidObserver observer) { observers.add(observer); }
    public void detach(BidObserver observer) { observers.remove(observer); }

    private void notifyObservers(BidTransaction newBid) {
        for (BidObserver observer : observers) {
            observer.update(this, newBid);
        }
    }

    // ==================== ĐẶT GIÁ (BigDecimal) ====================
    public boolean placeBid(Bidder bidder, BigDecimal amount) {
        bidLock.lock();
        try {
            // 1. Trạng thái
            if (status != AuctionStatus.RUNNING) {
                throw new IllegalStateException("Phiên đấu giá không ở trạng thái RUNNING");
            }
            // 2. Thời gian
            if (LocalDateTime.now().isAfter(endTime)) {
                finishAuction();
                throw new IllegalStateException("Phiên đấu giá đã kết thúc");
            }

            // 3. Kiểm tra giá hợp lệ
            BigDecimal minRequired;
            if (currentHighestBid == null) {
                minRequired = item.getStartingPrice();
            } else {
                // Bước giá tối thiểu là 1.00 (có thể cấu hình)
                minRequired = currentHighestBid.getAmount().add(new BigDecimal("1.00"));
            }

            if (amount.compareTo(minRequired) < 0) {
                throw new IllegalArgumentException("Giá đặt phải >= " + minRequired);
            }

            // 4. Tạo giao dịch mới
            BidTransaction newBid = new BidTransaction(bidder, this, amount);
            currentHighestBid = newBid;
            bidHistory.add(newBid);
            item.setCurrentPrice(amount);
            updatedAt = LocalDateTime.now();

            // 5. Thông báo realtime
            notifyObservers(newBid);

            return true;
        } finally {
            bidLock.unlock();
        }
    }

    // ==================== CHUYỂN TRẠNG THÁI ====================
    public void startAuction() {
        if (status != AuctionStatus.OPEN) {
            throw new IllegalStateException("Chỉ có thể bắt đầu phiên từ trạng thái OPEN");
        }
        status = AuctionStatus.RUNNING;
        updatedAt = LocalDateTime.now();
    }

    public void finishAuction() {
        bidLock.lock();
        try {
            if (status == AuctionStatus.RUNNING) {
                status = AuctionStatus.FINISHED;
                updatedAt = LocalDateTime.now();
            }
        } finally {
            bidLock.unlock();
        }
    }

    public void markAsPaid() {
        if (status == AuctionStatus.FINISHED) {
            status = AuctionStatus.PAID;
            updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("Chỉ có thể chuyển sang PAID từ FINISHED");
        }
    }

    public void cancelAuction() {
        bidLock.lock();
        try {
            if (status == AuctionStatus.OPEN || status == AuctionStatus.RUNNING) {
                status = AuctionStatus.CANCELED;
                updatedAt = LocalDateTime.now();
            } else {
                throw new IllegalStateException("Không thể hủy phiên ở trạng thái " + status);
            }
        } finally {
            bidLock.unlock();
        }
    }

    // ==================== GETTERS ====================
    public String getId() { return id; }
    public Item getItem() { return item; }
    public AuctionStatus getStatus() { return status; }
    public BidTransaction getCurrentHighestBid() { return currentHighestBid; }
    public List<BidTransaction> getBidHistory() { return new ArrayList<>(bidHistory); }

    private String generateId() {
        return "AUC-" + System.currentTimeMillis();
    }
}