package com.example.legalnect.Users.TopLawyers;

public class TopLawyersModel {
    private String name;
    private String address;
    private String fee;
    private String phone;

    public TopLawyersModel(String name, String address, String fee, String phone) {
        this.name = name;
        this.address = address;
        this.fee = fee;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getFee() { return fee; }
    public String getPhone() { return phone; }
}

