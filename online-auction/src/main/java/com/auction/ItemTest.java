package com.auction;

import com.auction.model.entity.Art;
import com.auction.model.entity.Electronics;
import com.auction.model.entity.Seller;

import java.math.BigDecimal;

public class ItemTest {
    public static void main(String[] args) {
        // Tạo seller
        Seller seller = new Seller("seller1", "pass", "s@a.com", "Seller One");

        // Tạo Electronics
        Electronics laptop = new Electronics();
        laptop.setName("Laptop Gaming");
        laptop.setDescription("Asus ROG Strix");
        laptop.setStartingPrice(new BigDecimal("2500.00"));
        laptop.setBrand("Asus");
        laptop.setModel("ROG Strix G16");
        laptop.setWarrantyMonths(24);
        laptop.setSeller(seller);

        // Tạo Art
        Art painting = new Art();
        painting.setName("Bức tranh hoa hướng dương");
        painting.setDescription("Bản sao của Van Gogh");
        painting.setStartingPrice(new BigDecimal("5000.00"));
        painting.setArtist("Vincent van Gogh");
        painting.setMedium("Sơn dầu");
        painting.setYearCreated(1889);
        painting.setSeller(seller);

        // Hiển thị thông tin
        System.out.println(laptop.getDisplayInfo());
        System.out.println("Giá khởi điểm: " + laptop.getStartingPrice());
        System.out.println("---");
        System.out.println(painting.getDisplayInfo());
        System.out.println("Giá khởi điểm: " + painting.getStartingPrice());
    }
}
