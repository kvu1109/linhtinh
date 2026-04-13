package com.auction.observer;

import com.auction.model.entity.Auction;
import com.auction.model.entity.BidTransaction;

public interface BidObserver {
    // Được gọi khi có một bid mới được chấp nhận trong phiên đấu giá
    void update(Auction auction, BidTransaction newBid);
}
