package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripora.adapters.BookingAdapter;
import com.example.tripora.models.Booking;
import com.example.tripora.utils.FirebaseManager;

import java.util.ArrayList;
import java.util.List;

public class MyTripsActivity extends AppCompatActivity {

    private RecyclerView rvBookings;
    private TextView tvEmptyTrips;
    private BookingAdapter adapter;
    private List<Booking> bookingList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_trips);

        rvBookings = findViewById(R.id.rvBookings);
        tvEmptyTrips = findViewById(R.id.tvEmptyTrips);

        bookingList = new ArrayList<>();
        rvBookings.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookingAdapter(this, bookingList);
        rvBookings.setAdapter(adapter);

        loadBookings();
        setupBottomNavigation();
    }

    private void loadBookings() {
        String userId = FirebaseManager.getCurrentUserId();
        FirebaseManager.getUserBookings(userId, bookings -> {
            bookingList.clear();
            if (bookings != null && !bookings.isEmpty()) {
                bookingList.addAll(bookings);
            } else {
                // Add sample booking for demo/academic display if empty
                bookingList.add(new Booking(
                        "bk_demo_1",
                        userId,
                        "John Doe",
                        "john.doe@tripora.com",
                        "pkg_1",
                        "Bali Paradise Escape",
                        "2025-06-15",
                        2,
                        2500.00,
                        "Credit Card",
                        "Confirmed",
                        System.currentTimeMillis()
                ));
            }
            adapter.notifyDataSetChanged();

            if (bookingList.isEmpty()) {
                tvEmptyTrips.setVisibility(View.VISIBLE);
                rvBookings.setVisibility(View.GONE);
            } else {
                tvEmptyTrips.setVisibility(View.GONE);
                rvBookings.setVisibility(View.VISIBLE);
            }
        });
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> {
            startActivity(new Intent(MyTripsActivity.this, MainActivity.class));
            finish();
        });
        findViewById(R.id.navExplore).setOnClickListener(v -> {
            startActivity(new Intent(MyTripsActivity.this, ExploreActivity.class));
            finish();
        });
        findViewById(R.id.navTrips).setOnClickListener(v -> {
            // Already trips
        });
        findViewById(R.id.navWishlist).setOnClickListener(v -> {
            startActivity(new Intent(MyTripsActivity.this, WishlistActivity.class));
            finish();
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            startActivity(new Intent(MyTripsActivity.this, ProfileActivity.class));
            finish();
        });
    }
}
