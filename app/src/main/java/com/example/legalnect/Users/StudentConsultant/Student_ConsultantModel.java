package com.example.legalnect.Users.StudentConsultant;

public class Student_ConsultantModel {
    private String name;
    private int iconRes;
    private String phone;

    public Student_ConsultantModel(String name, int iconRes, String phone) {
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
