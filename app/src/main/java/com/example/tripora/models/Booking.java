package com.example.tripora.models;

import java.io.Serializable;

public class Booking implements Serializable {
    private String bookingId;
    private String userId;
    private String travelerName;
    private String email;
    private String packageId;
    private String packageName;
    private String travelDate;
    private int numberOfTravelers;
    private double totalPrice;
    private String paymentPreference;
    private String bookingStatus;
    private long createdAt;

    public Booking() {
        // Required for Firestore
    }

    public Booking(String bookingId, String userId, String travelerName, String email,
                   String packageId, String packageName, String travelDate,
                   int numberOfTravelers, double totalPrice, String paymentPreference,
                   String bookingStatus, long createdAt) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.travelerName = travelerName;
        this.email = email;
        this.packageId = packageId;
        this.packageName = packageName;
        this.travelDate = travelDate;
        this.numberOfTravelers = numberOfTravelers;
        this.totalPrice = totalPrice;
        this.paymentPreference = paymentPreference;
        this.bookingStatus = bookingStatus;
        this.createdAt = createdAt;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String travelerName) { this.travelerName = travelerName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPackageId() { return packageId; }
    public void setPackageId(String packageId) { this.packageId = packageId; }

    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }

    public String getTravelDate() { return travelDate; }
    public void setTravelDate(String travelDate) { this.travelDate = travelDate; }

    public int getNumberOfTravelers() { return numberOfTravelers; }
    public void setNumberOfTravelers(int numberOfTravelers) { this.numberOfTravelers = numberOfTravelers; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getPaymentPreference() { return paymentPreference; }
    public void setPaymentPreference(String paymentPreference) { this.paymentPreference = paymentPreference; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}
