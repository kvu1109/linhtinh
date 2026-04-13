package com.auction.factory;

import java.util.HashMap;
import java.util.Map;

public class ItemFactoryProvider {
    private static final Map<String, ItemFactory> factories = new HashMap<>();

    static {
        factories.put("ELECTRONICS", new ElectronicsFactory());
        factories.put("ART", new ArtFactory());
        factories.put("VEHICLE", new VehicleFactory());
    }

    public static ItemFactory getFactories(String itemType) {
        ItemFactory factory = factories.get(itemType.toUpperCase());
        if (factory == null) {
            throw new IllegalArgumentException("Chưa hỗ trợ loại sản phẩm: " + itemType);
        }
        return factory;
    }
}
