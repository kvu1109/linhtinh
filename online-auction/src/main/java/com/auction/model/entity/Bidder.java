package com.auction.model.entity;

import com.auction.model.enums.Role;
import com.auction.observer.BidObserver;

import java.math.BigDecimal;

public class Bidder extends User implements BidObserver {

    private BigDecimal balance = BigDecimal.ZERO;
    private boolean autoBidEnabled = false;
    private BigDecimal maxAutoBid;
    private BigDecimal autoBidIncrement;

    public Bidder(String username, String password, String email, String fullName) {
        super();
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.role = Role.BIDDER;
    }

    // --------------------- BALANCE ---------------------
    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
        }
    }

    public boolean withdraw(BigDecimal amount) {
        if (balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
            return true;
        }
        return false;
    }

    // --------------------- AUTO-BIDDING ---------------------
    public void enableAutoBid(BigDecimal max, BigDecimal increment) {
        if (max.compareTo(BigDecimal.ZERO) <= 0 || increment.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Giá trị phải lớn hơn 0");
        }
        this.autoBidEnabled = true;
        this.maxAutoBid = max;
        this.autoBidIncrement = increment;
    }

    public void disableAutoBid() {
        this.autoBidEnabled = false;
        this.maxAutoBid = null;
        this.autoBidIncrement = null;
    }

    public boolean isAutoBidEnabled() {
        return autoBidEnabled;
    }

    public BigDecimal getMaxAutoBid() {
        return maxAutoBid;
    }

    public BigDecimal getAutoBidIncrement() {
        return autoBidIncrement;
    }

    // --------------------- ĐẤU GIÁ ---------------------
    /**
     * Đặt giá thủ công.
     */
    public boolean placeBid(Auction auction, BigDecimal amount) {
        if (!active) {
            throw new IllegalStateException("Tài khoản bị khóa, không thể đấu giá.");
        }
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Số dư không đủ để đặt giá.");
        }
        return auction.placeBid(this, amount);
    }

    // --------------------- OBSERVER ---------------------
    @Override
    public void update(Auction auction, BidTransaction newBid) {
        // Cập nhật realtime (sẽ được gọi từ Auction)
        System.out.println("[Bidder " + username + "] Phiên " + auction.getId() +
                " có giá mới: " + newBid.getAmount() + " bởi " + newBid.getBidder().getUsername());
        // TODO: Gửi tín hiệu đến JavaFX UI (Platform.runLater)
    }

    @Override
    public boolean hasPermission(String action) {
        return action.equals("BID") || action.equals("VIEW_AUCTION");
    }
}