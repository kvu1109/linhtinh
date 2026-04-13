package com.auction.model.entity;

import com.auction.model.enums.Role;

public abstract class User extends Entity {
    protected String username;
    protected String password;      // Trong thực tế nên mã hóa
    protected String email;
    protected String fullName;
    protected Role role;
    protected boolean active;       // Trạng thái tài khoản (bị khóa hay không)

    public User() {
        this.active = true;         // Mặc định tài khoản hoạt động
    }

    // Phương thức xác thực đăng nhập (demo)
    public boolean login(String password) {
        return this.password.equals(password);
    }

    // Getter / Setter
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Phương thức kiểm tra quyền (có thể override ở lớp con)
    public boolean hasPermission(String action) {
        return false; // Mặc định không có quyền
    }

    @Override
    public String toString() {
        return String.format("User{username='%s', email='%s', role=%s, active=%s}",
                username, email, role, active);
    }
}