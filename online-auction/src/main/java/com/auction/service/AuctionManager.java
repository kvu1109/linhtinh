package com.auction.service;

import com.auction.model.entity.Auction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

// Singleton cho AuctionManager
// Sử dụng ConcurrentHashMap và ReadWriteLock để đảm bảo an toàn luồng
public class AuctionManager {
    // Singleton instance
    private static AuctionManager instance;

    // Dữ liệu
    private final Map<String, Auction> activeAuctions;
    private final ReentrantReadWriteLock auctionLock;

    // Private Constructor
    private AuctionManager() {
        activeAuctions = new ConcurrentHashMap<>();
        auctionLock = new ReentrantReadWriteLock();
    }

    private static synchronized AuctionManager getInstance() {
        if (instance == null) {
            instance = new AuctionManager();
        }
        return instance;
    }

    // Đăng ký 1 phiên đấu giá mới
    public void registerAuction(Auction auction) {
        auctionLock.writeLock().lock();
        try {
            activeAuctions.put(auction.getId(), auction);
        } finally {
            auctionLock.writeLock().unlock();
        }
    }

    // Lấy phiên đấu giá theo ID
    public Auction getAuction(String id) {
        auctionLock.readLock().lock();
        try {
            return activeAuctions.get(id);
        } finally {
            auctionLock.readLock().unlock();
        }
    }

    // Lấy danh sách tất cả phiên đấu giá đang hoạt động
    public List<Auction> getAllActiveAuctions() {
        auctionLock.readLock().lock();
        try {
            return new ArrayList<>(activeAuctions.values());
        } finally {
            auctionLock.readLock().unlock();
        }
    }

    // Xóa phiên đấu giá khi kết thúc (có thể chuyển sang trạng thái Finished trước khi xóa)
    public void removeAuction(String id) {
        auctionLock.writeLock().lock();
        try {
            activeAuctions.remove(id);
        } finally {
            auctionLock.writeLock().unlock();
        }
    }

    // Xử lý đấu giá tự động, sẽ được gọi khi mỗi khi có bid mới
    public void processAutoBids(Auction auction) {

    }
}
