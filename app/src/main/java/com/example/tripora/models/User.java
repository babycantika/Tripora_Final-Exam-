package com.example.tripora.models;

public class User {
    private String uid;
    private String fullName;
    private String email;
    private String profileImage;
    private long createdAt;

    public User() {
        // Required for Firestore
    }

    public User(String uid, String fullName, String email, String profileImage, long createdAt) {
        this.uid = uid;
        this.fullName = fullName;
        this.email = email;
        this.profileImage = profileImage;
        this.createdAt = createdAt;
    }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}
