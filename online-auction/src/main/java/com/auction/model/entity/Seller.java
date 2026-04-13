package com.auction.model.entity;

import com.auction.model.enums.Role;
import com.auction.model.enums.ItemStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Seller extends User {

    private List<Item> listedItems;
    private double rating;          // Điểm đánh giá (0 - 5)

    public Seller(String username, String password, String email, String fullName) {
        super();
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.role = Role.SELLER;
        this.listedItems = new ArrayList<>();
        this.rating = 0.0;
    }

    // --------------------- QUẢN LÝ SẢN PHẨM ---------------------
    public void createItem(Item item) {
        if (!active) {
            throw new IllegalStateException("Tài khoản bị khóa, không thể tạo sản phẩm.");
        }
        item.setSeller(this);
        item.setStatus(ItemStatus.DRAFT);
        listedItems.add(item);
    }

    public void updateItem(Item item, String name, String description, BigDecimal startingPrice) {
        if (!listedItems.contains(item)) {
            throw new IllegalArgumentException("Sản phẩm không thuộc về người bán này.");
        }
        if (item.getStatus() != ItemStatus.DRAFT) {
            throw new IllegalStateException("Chỉ có thể sửa sản phẩm ở trạng thái DRAFT.");
        }
        item.setName(name);
        item.setDescription(description);
        item.setStartingPrice(startingPrice);
    }

    public void deleteItem(Item item) {
        if (item.getStatus() == ItemStatus.DRAFT) {
            listedItems.remove(item);
            item.setStatus(ItemStatus.CANCELLED);
        } else {
            throw new IllegalStateException("Không thể xóa sản phẩm đã được phê duyệt hoặc đang đấu giá.");
        }
    }

    public List<Item> getListedItems() {
        return new ArrayList<>(listedItems);
    }

    // --------------------- ĐẤU GIÁ ---------------------
    /**
     * Hủy phiên đấu giá của sản phẩm (chỉ khi chưa bắt đầu hoặc đang diễn ra).
     */
    public boolean cancelAuction(Auction auction) {
        if (auction.getItem().getSeller().equals(this)) {
            auction.cancelAuction();
            return true;
        }
        return false;
    }

    // --------------------- GETTER / SETTER ---------------------
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Điểm đánh giá phải từ 0 đến 5.");
        }
        this.rating = rating;
    }

    @Override
    public boolean hasPermission(String action) {
        return action.equals("CREATE_ITEM") || action.equals("EDIT_ITEM") || action.equals("VIEW_AUCTION");
    }
}