package com.example.tripora.models;

import java.io.Serializable;
import java.util.List;

public class TravelPackage implements Serializable {
    private String packageId;
    private String packageName;
    private String destination;
    private String country;
    private String description;
    private double price;
    private String duration;
    private String category;
    private String imageUrl;
    private float rating;
    private boolean available;
    private List<String> facilities;
    private List<String> itinerary;

    public TravelPackage() {
        // Required for Firestore
    }

    public TravelPackage(String packageId, String packageName, String destination, String country,
                         String description, double price, String duration, String category,
                         String imageUrl, float rating, boolean available,
                         List<String> facilities, List<String> itinerary) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.destination = destination;
        this.country = country;
        this.description = description;
        this.price = price;
        this.duration = duration;
        this.category = category;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.available = available;
        this.facilities = facilities;
        this.itinerary = itinerary;
    }

    public String getPackageId() { return packageId; }
    public void setPackageId(String packageId) { this.packageId = packageId; }

    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public List<String> getFacilities() { return facilities; }
    public void setFacilities(List<String> facilities) { this.facilities = facilities; }

    public List<String> getItinerary() { return itinerary; }
    public void setItinerary(List<String> itinerary) { this.itinerary = itinerary; }
}
