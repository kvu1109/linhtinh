package com.auction.factory;

import com.auction.model.entity.Art;
import com.auction.model.entity.Item;
import java.math.BigDecimal;
import java.util.Map;

public class ArtFactory implements ItemFactory {
    @Override
    public Item createItem(Map<String, Object> data) {
        Art item = new Art();
        item.setName((String) data.get("name"));
        item.setDescription((String) data.get("description"));
        item.setStartingPrice(new BigDecimal(data.get("startingPrice").toString()));
        item.setArtist((String) data.get("artist"));
        item.setMedium((String) data.get("medium"));
        item.setYearCreated((Integer) data.get("yearCreated"));
        return item;
    }
}
