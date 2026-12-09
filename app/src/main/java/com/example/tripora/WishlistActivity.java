package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripora.adapters.TravelPackageAdapter;
import com.example.tripora.models.TravelPackage;
import com.example.tripora.utils.Constants;
import com.example.tripora.utils.SampleData;

import java.util.ArrayList;
import java.util.List;

public class WishlistActivity extends AppCompatActivity implements TravelPackageAdapter.OnItemClickListener {

    private RecyclerView rvWishlist;
    private TextView tvEmptyWishlist;
    private List<TravelPackage> wishlistPackages;
    private TravelPackageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        rvWishlist = findViewById(R.id.rvWishlist);
        tvEmptyWishlist = findViewById(R.id.tvEmptyWishlist);

        wishlistPackages = new ArrayList<>();
        // Pre-populate with first two sample packages for demo/academic display
        List<TravelPackage> all = SampleData.getSamplePackages();
        if (!all.isEmpty()) {
            wishlistPackages.add(all.get(0));
            wishlistPackages.add(all.get(3));
        }

        rvWishlist.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TravelPackageAdapter(this, wishlistPackages, this);
        rvWishlist.setAdapter(adapter);

        updateEmptyState();
        setupBottomNavigation();
    }

    private void updateEmptyState() {
        if (wishlistPackages.isEmpty()) {
            tvEmptyWishlist.setVisibility(View.VISIBLE);
            rvWishlist.setVisibility(View.GONE);
        } else {
            tvEmptyWishlist.setVisibility(View.GONE);
            rvWishlist.setVisibility(View.VISIBLE);
        }
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> {
            startActivity(new Intent(WishlistActivity.this, MainActivity.class));
            finish();
        });
        findViewById(R.id.navExplore).setOnClickListener(v -> {
            startActivity(new Intent(WishlistActivity.this, ExploreActivity.class));
            finish();
        });
        findViewById(R.id.navTrips).setOnClickListener(v -> {
            startActivity(new Intent(WishlistActivity.this, MyTripsActivity.class));
            finish();
        });
        findViewById(R.id.navWishlist).setOnClickListener(v -> {
            // Already wishlist
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            startActivity(new Intent(WishlistActivity.this, ProfileActivity.class));
            finish();
        });
    }

    @Override
    public void onItemClick(TravelPackage travelPackage) {
        Intent intent = new Intent(WishlistActivity.this, DetailActivity.class);
        intent.putExtra(Constants.EXTRA_PACKAGE, travelPackage);
        startActivity(intent);
    }

    @Override
    public void onWishlistClick(TravelPackage travelPackage) {
        wishlistPackages.remove(travelPackage);
        adapter.notifyDataSetChanged();
        updateEmptyState();
        Toast.makeText(this, "Removed from Wishlist", Toast.LENGTH_SHORT).show();
    }
}
