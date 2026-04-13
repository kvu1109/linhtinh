package com.auction.factory;

import com.auction.model.entity.Electronics;
import com.auction.model.entity.Item;

import java.math.BigDecimal;
import java.util.Map;

public class ElectronicsFactory implements ItemFactory {
    @Override
    // ElectronicsFactory.java
    public Item createItem(Map<String, Object> data) {
        Electronics item = new Electronics();
        item.setName((String) data.get("name"));
        item.setDescription((String) data.get("description"));
        // Chuyển đổi từ String hoặc Number sang BigDecimal an toàn
        Object priceObj = data.get("startingPrice");
        BigDecimal startingPrice;
        if (priceObj instanceof BigDecimal) {
            startingPrice = (BigDecimal) priceObj;
        } else {
            startingPrice = new BigDecimal(priceObj.toString());
        }
        item.setStartingPrice(startingPrice);
        item.setBrand((String) data.get("brand"));
        item.setModel((String) data.get("model"));
        item.setWarrantyMonths((Integer) data.get("warrantyMonths"));
        return item;
    }
}
