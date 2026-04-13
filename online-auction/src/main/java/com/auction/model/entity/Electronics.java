package com.auction.model.entity;

public class Electronics extends Item {
    private String brand;
    private String model;
    private int warrantyMonths; // Thời gian bảo hành (tháng)

    public Electronics() {
        super();
    }

    // --------------------- GETTER / SETTER ---------------------
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Điện tử] %s - %s %s (Bảo hành: %d tháng)",
                name, brand, model, warrantyMonths);
    }
}