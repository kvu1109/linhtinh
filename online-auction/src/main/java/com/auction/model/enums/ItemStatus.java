package com.auction.model.enums;

/**
 * Enum đại diện cho trạng thái của một sản phẩm (Item) trong hệ thống.
 */
public enum ItemStatus {
    DRAFT("Bản nháp"),
    APPROVED("Đã duyệt"),
    IN_AUCTION("Đang đấu giá"),
    SOLD("Đã bán"),
    CANCELLED("Đã hủy");

    private final String displayName;

    ItemStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Chuyển đổi từ chuỗi (không phân biệt hoa thường) thành enum.
     * Hữu ích khi đọc dữ liệu từ file hoặc cơ sở dữ liệu.
     */
    public static ItemStatus fromString(String text) {
        for (ItemStatus status : ItemStatus.values()) {
            if (status.name().equalsIgnoreCase(text)) {
                return status;
            }
        }
        return null; // hoặc throw new IllegalArgumentException("Trạng thái không hợp lệ: " + text);
    }

    @Override
    public String toString() {
        return displayName;
    }
}