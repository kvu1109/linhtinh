package com.auction.factory;

import com.auction.model.entity.Item;
import com.auction.model.entity.Vehicle;
import java.math.BigDecimal;
import java.util.Map;

public class VehicleFactory implements ItemFactory {
    @Override
    public Item createItem(Map<String, Object> data) {
        Vehicle item = new Vehicle();
        item.setName((String) data.get("name"));
        item.setDescription((String) data.get("description"));
        item.setStartingPrice(new BigDecimal(data.get("startingPrice").toString()));
        item.setMake((String) data.get("make"));
        item.setModel((String) data.get("model"));
        item.setYear((Integer) data.get("year"));
        item.setMileage((Integer) data.get("mileage"));
        return item;
    }
}
