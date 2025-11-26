package com.example.cwcontactdatabaselolamphong;

public class Contact {
    int id;
    String name;
    String dob;
    String email;
    int avatarResource; // Lưu ID của hình ảnh (R.drawable.xxx)

    public Contact(int id, String name, String dob, String email, int avatarResource) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.avatarResource = avatarResource;
    }

    // Getters
    public String getName() { return name; }
    public String getDob() { return dob; }
    public String getEmail() { return email; }
    public int getAvatarResource() { return avatarResource; }
}