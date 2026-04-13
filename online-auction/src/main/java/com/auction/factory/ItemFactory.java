package com.auction.factory;

import com.auction.model.entity.Item;
import java.util.Map;

public interface ItemFactory {
    Item createItem(Map<String, Object> data);
}
