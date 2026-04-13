package com.auction.model.enums;

/**
 * Enum đại diện cho vai trò của người dùng trong hệ thống đấu giá.
 */
public enum Role {
    BIDDER("Người đấu giá"),
    SELLER("Người bán"),
    ADMIN("Quản trị viên");

    private final String displayName;

    // Constructor
    Role(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Lấy tên hiển thị tiếng Việt của vai trò.
     * @return Chuỗi mô tả vai trò.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Chuyển đổi từ chuỗi sang enum (hữu ích khi đọc dữ liệu từ file/DB).
     * @param text Chuỗi cần chuyển (không phân biệt hoa thường).
     * @return com.auction.model.enums.Role tương ứng hoặc null nếu không khớp.
     */
    public static Role fromString(String text) {
        for (Role role : Role.values()) {
            if (role.name().equalsIgnoreCase(text)) {
                return role;
            }
        }
        return null; // hoặc throw IllegalArgumentException
    }

    @Override
    public String toString() {
        return displayName;
    }
}