package com.auction;

import com.auction.model.entity.Admin;
import com.auction.model.entity.Bidder;
import com.auction.model.entity.Electronics;
import com.auction.model.entity.Seller;

import java.math.BigDecimal;

public class UserTest {
    public static void main(String[] args) {
        // Tạo các user
        Bidder bidder = new Bidder("john", "123", "john@mail.com", "John Doe");
        Seller seller = new Seller("alice", "456", "alice@shop.com", "Alice Shop");
        Admin admin = new Admin("admin", "admin", "admin@auction.com", "System Admin");

        // Kiểm tra đăng nhập
        System.out.println("Bidder login: " + bidder.login("123")); // true
        System.out.println("Seller role: " + seller.getRole());     // SELLER
        System.out.println("Admin active: " + admin.isActive());    // true

        // Admin khóa bidder
        admin.suspendUser(bidder);
        System.out.println("Bidder active after suspend: " + bidder.isActive()); // false

        // Seller tạo sản phẩm
        Electronics phone = new Electronics();
        phone.setName("iPhone");
        phone.setStartingPrice(new BigDecimal("1000"));
        seller.createItem(phone);
        System.out.println("Item status: " + phone.getStatus());    // DRAFT

        // Admin phê duyệt
        admin.approveItem(phone);
        System.out.println("Item status after approve: " + phone.getStatus()); // APPROVED
    }
}