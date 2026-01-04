package com.example.legalnect.Users.Emergency;

public class EmergencyContact {
    private String name;
    private int iconRes;
    private String phone;

    public EmergencyContact(String name, int iconRes, String phone) {
        this.name = name;
        this.iconRes = iconRes;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public int getIconRes() {
        return iconRes;
    }

    public String getPhone() {
        return phone;
    }
}