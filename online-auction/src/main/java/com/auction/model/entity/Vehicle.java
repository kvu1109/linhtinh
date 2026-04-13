package com.auction.model.entity;

public class Vehicle extends Item {
    private String make;        // Hãng sản xuất
    private String model;
    private int year;
    private int mileage;        // Số km đã đi

    public Vehicle() {
        super();
    }

    // --------------------- GETTER / SETTER ---------------------
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Xe cộ] %s - %s %s (%d, ODO: %d km)",
                name, make, model, year, mileage);
    }
}