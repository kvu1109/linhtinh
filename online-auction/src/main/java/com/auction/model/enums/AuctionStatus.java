package com.auction.model.enums;

/**
 * Enum đại diện cho trạng thái của một phiên đấu giá.
 */
public enum AuctionStatus {
    OPEN("Sắp mở"),
    RUNNING("Đang diễn ra"),
    FINISHED("Đã kết thúc"),
    PAID("Đã thanh toán"),
    CANCELED("Đã hủy");

    private final String displayName;

    AuctionStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Chuyển đổi từ chuỗi sang enum (bỏ qua hoa thường).
     */
    public static AuctionStatus fromString(String text) {
        for (AuctionStatus status : AuctionStatus.values()) {
            if (status.name().equalsIgnoreCase(text)) {
                return status;
            }
        }
        return null; // hoặc throw exception
    }

    @Override
    public String toString() {
        return displayName;
    }
}