package com.example.legalnect.Users.LegalDocs;

import java.io.Serializable;

public class DocumentModel implements Serializable {

    private String title;
    private int icon; // drawable resource
    private String charge; // ✅ New field added

    // Empty constructor (optional but helpful)
    public DocumentModel() { }

    // ✅ Updated constructor with charge
    public DocumentModel(String title, int icon, String charge) {
        this.title = title;
        this.icon = icon;
        this.charge = charge;
    }

    // Getters & Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public String getCharge() {
        return charge;
    }

    public void setCharge(String charge) {
        this.charge = charge;
    }

    @Override
    public String toString() {
        return "DocumentModel{" +
                "title='" + title + '\'' +
                ", icon=" + icon +
                ", charge='" + charge + '\'' +
                '}';
    }
}
