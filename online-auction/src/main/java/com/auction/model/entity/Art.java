package com.auction.model.entity;

public class Art extends Item {
    private String artist;
    private String medium;      // Chất liệu (sơn dầu, màu nước...)
    private int yearCreated;

    public Art() {
        super();
    }

    // --------------------- GETTER / SETTER ---------------------
    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getMedium() {
        return medium;
    }

    public void setMedium(String medium) {
        this.medium = medium;
    }

    public int getYearCreated() {
        return yearCreated;
    }

    public void setYearCreated(int yearCreated) {
        this.yearCreated = yearCreated;
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Tác phẩm nghệ thuật] %s - Tác giả: %s (%d, %s)",
                name, artist, yearCreated, medium);
    }
}