package com.auction.model.entity;

import com.auction.model.enums.ItemStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Item extends Entity {
    protected String name;
    protected String description;
    protected BigDecimal startingPrice;
    protected BigDecimal currentPrice;
    protected Seller seller;
    protected ItemStatus status;
    protected List<String> imageUrls;   // Danh sách ảnh sản phẩm

    public Item() {
        this.status = ItemStatus.DRAFT;
        this.imageUrls = new ArrayList<>();
        this.currentPrice = BigDecimal.ZERO;
    }

    // Phương thức trừu tượng – mỗi loại item sẽ tự định nghĩa cách hiển thị
    public abstract String getDisplayInfo();

    // --------------------- GETTER / SETTER ---------------------
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(BigDecimal startingPrice) {
        this.startingPrice = startingPrice;
        // Khi chưa có bid, currentPrice = startingPrice
        if (currentPrice == null || currentPrice.compareTo(BigDecimal.ZERO) == 0) {
            this.currentPrice = startingPrice;
        }
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public void addImageUrl(String url) {
        this.imageUrls.add(url);
    }
}