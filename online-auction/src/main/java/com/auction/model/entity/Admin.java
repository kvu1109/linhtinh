package com.auction.model.entity;

import com.auction.model.enums.Role;
import com.auction.model.enums.ItemStatus;
import com.auction.model.enums.AuctionStatus;

import java.util.ArrayList;
import java.util.List;

public class Admin extends User {

    private List<String> permissions;

    public Admin(String username, String password, String email, String fullName) {
        super();
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.role = Role.ADMIN;
        this.permissions = new ArrayList<>();
        // Thêm quyền mặc định
        permissions.add("APPROVE_ITEM");
        permissions.add("SUSPEND_USER");
        permissions.add("VIEW_ALL_AUCTIONS");
        permissions.add("RESOLVE_DISPUTE");
        permissions.add("FORCE_CANCEL_AUCTION");
    }

    // --------------------- QUẢN LÝ SẢN PHẨM ---------------------
    public void approveItem(Item item) {
        if (item.getStatus() == ItemStatus.DRAFT) {
            item.setStatus(ItemStatus.APPROVED);
        } else {
            throw new IllegalStateException("Chỉ có thể phê duyệt sản phẩm ở trạng thái DRAFT.");
        }
    }

    public void rejectItem(Item item, String reason) {
        if (item.getStatus() == ItemStatus.DRAFT || item.getStatus() == ItemStatus.APPROVED) {
            item.setStatus(ItemStatus.CANCELLED);
            System.out.println("[Admin] Sản phẩm '" + item.getName() + "' bị từ chối. Lý do: " + reason);
        } else {
            throw new IllegalStateException("Không thể từ chối sản phẩm ở trạng thái " + item.getStatus());
        }
    }

    // --------------------- QUẢN LÝ NGƯỜI DÙNG ---------------------
    public void suspendUser(User user) {
        user.setActive(false);
        System.out.println("[Admin] Tài khoản '" + user.getUsername() + "' đã bị khóa.");
    }

    public void unsuspendUser(User user) {
        user.setActive(true);
        System.out.println("[Admin] Tài khoản '" + user.getUsername() + "' đã được mở khóa.");
    }

    // --------------------- GIÁM SÁT ĐẤU GIÁ ---------------------
    public List<Auction> viewAllAuctions() {
        // Sẽ lấy từ AuctionManager
        return new ArrayList<>();
    }

    public void forceCancelAuction(Auction auction, String reason) {
        if (auction.getStatus() == AuctionStatus.RUNNING || auction.getStatus() == AuctionStatus.OPEN) {
            auction.cancelAuction();
            System.out.println("[Admin] Phiên đấu giá '" + auction.getId() + "' bị hủy. Lý do: " + reason);
        } else {
            throw new IllegalStateException("Không thể hủy phiên ở trạng thái " + auction.getStatus());
        }
    }

    public void resolveDispute(BidTransaction disputedBid, String resolution) {
        System.out.println("[Admin] Tranh chấp giao dịch " + disputedBid.getId() +
                " đã được giải quyết: " + resolution);
    }

    // --------------------- PERMISSIONS ---------------------
    public List<String> getPermissions() {
        return new ArrayList<>(permissions);
    }

    public void addPermission(String permission) {
        if (!permissions.contains(permission)) {
            permissions.add(permission);
        }
    }

    @Override
    public boolean hasPermission(String action) {
        return permissions.contains(action);
    }
}