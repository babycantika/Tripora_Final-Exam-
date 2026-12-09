package com.example.tripora.utils;

import android.util.Log;

import com.example.tripora.models.Booking;
import com.example.tripora.models.TravelPackage;
import com.example.tripora.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirebaseManager {
    private static final String TAG = "FirebaseManager";

    public static FirebaseAuth getAuth() {
        try {
            return FirebaseAuth.getInstance();
        } catch (Exception e) {
            Log.e(TAG, "FirebaseAuth not initialized: " + e.getMessage());
            return null;
        }
    }

    public static FirebaseFirestore getFirestore() {
        try {
            return FirebaseFirestore.getInstance();
        } catch (Exception e) {
            Log.e(TAG, "FirebaseFirestore not initialized: " + e.getMessage());
            return null;
        }
    }

    public static String getCurrentUserId() {
        FirebaseAuth auth = getAuth();
        if (auth != null && auth.getCurrentUser() != null) {
            return auth.getCurrentUser().getUid();
        }
        return "guest_user";
    }

    public static String getCurrentUserEmail() {
        FirebaseAuth auth = getAuth();
        if (auth != null && auth.getCurrentUser() != null && auth.getCurrentUser().getEmail() != null) {
            return auth.getCurrentUser().getEmail();
        }
        return "guest@tripora.com";
    }

    public static void saveUserProfile(String uid, String fullName, String email, OnCompleteListener<Boolean> listener) {
        FirebaseFirestore db = getFirestore();
        if (db == null) {
            if (listener != null) listener.onComplete(true); // Fallback for local testing without google-services.json
            return;
        }
        User user = new User(uid, fullName, email, "", System.currentTimeMillis());
        db.collection(Constants.COLLECTION_USERS).document(uid)
                .set(user)
                .addOnSuccessListener(aVoid -> {
                    if (listener != null) listener.onComplete(true);
                })
                .addOnFailureListener(e -> {
                    Log.e(TAG, "Error saving user profile", e);
                    if (listener != null) listener.onComplete(false);
                });
    }

    public static void createBooking(Booking booking, OnCompleteListener<Boolean> listener) {
        FirebaseFirestore db = getFirestore();
        if (db == null) {
            if (listener != null) listener.onComplete(true);
            return;
        }
        String docId = db.collection(Constants.COLLECTION_BOOKINGS).document().getId();
        booking.setBookingId(docId);
        db.collection(Constants.COLLECTION_BOOKINGS).document(docId)
                .set(booking)
                .addOnSuccessListener(aVoid -> {
                    if (listener != null) listener.onComplete(true);
                })
                .addOnFailureListener(e -> {
                    Log.e(TAG, "Error creating booking", e);
                    if (listener != null) listener.onComplete(false);
                });
    }

    public static void getUserBookings(String userId, OnCompleteListener<List<Booking>> listener) {
        FirebaseFirestore db = getFirestore();
        if (db == null) {
            if (listener != null) listener.onComplete(new ArrayList<>());
            return;
        }
        db.collection(Constants.COLLECTION_BOOKINGS)
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<Booking> list = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        Booking b = doc.toObject(Booking.class);
                        list.add(b);
                    }
                    if (listener != null) listener.onComplete(list);
                })
                .addOnFailureListener(e -> {
                    Log.e(TAG, "Error getting bookings", e);
                    if (listener != null) listener.onComplete(new ArrayList<>());
                });
    }

    public interface OnCompleteListener<T> {
        void onComplete(T result);
    }
}
