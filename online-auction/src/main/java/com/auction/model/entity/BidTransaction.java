package com.auction.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BidTransaction extends Entity {
    private Bidder bidder;
    private Auction auction;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public BidTransaction(Bidder bidder, Auction auction, BigDecimal amount) {
        this.id = generateId();
        this.bidder = bidder;
        this.auction = auction;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.createdAt = this.timestamp;
        this.updatedAt = this.timestamp;
    }

    public Bidder getBidder() { return bidder; }
    public Auction getAuction() { return auction; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }

    private String generateId() {
        return "BID-" + System.currentTimeMillis() + "-" + bidder.getUsername();
    }
}