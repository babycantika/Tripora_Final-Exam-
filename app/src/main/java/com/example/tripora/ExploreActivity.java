package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class ExploreActivity extends AppCompatActivity implements TravelPackageAdapter.OnItemClickListener {

    private RecyclerView rvExplorePackages;
    private TextView tvEmptyState;
    private TravelPackageAdapter adapter;
    private List<TravelPackage> allPackages;
    private List<TravelPackage> displayedPackages;
    private String currentQuery = "";
    private String currentCategory = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        rvExplorePackages = findViewById(R.id.rvExplorePackages);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        TextInputEditText etSearchExplore = findViewById(R.id.etSearchExplore);

        allPackages = SampleData.getSamplePackages();
        displayedPackages = new ArrayList<>(allPackages);

        rvExplorePackages.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TravelPackageAdapter(this, displayedPackages, this);
        rvExplorePackages.setAdapter(adapter);

        etSearchExplore.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString() : "";
                filterPackages();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        setupCategoryChips();
        setupBottomNavigation();
    }

    private void setupCategoryChips() {
        findViewById(R.id.chipAll).setOnClickListener(v -> { currentCategory = "All"; filterPackages(); });
        findViewById(R.id.chipIndonesia).setOnClickListener(v -> { currentCategory = "Indonesia"; filterPackages(); });
        findViewById(R.id.chipLuxury).setOnClickListener(v -> { currentCategory = "Luxury"; filterPackages(); });
        findViewById(R.id.chipCulture).setOnClickListener(v -> { currentCategory = "Culture"; filterPackages(); });
        findViewById(R.id.chipAdventure).setOnClickListener(v -> { currentCategory = "Adventure"; filterPackages(); });
    }

    private void filterPackages() {
        displayedPackages.clear();
        for (TravelPackage pkg : allPackages) {
            boolean matchesQuery = pkg.getPackageName().toLowerCase().contains(currentQuery.toLowerCase()) ||
                    pkg.getDestination().toLowerCase().contains(currentQuery.toLowerCase()) ||
                    pkg.getCountry().toLowerCase().contains(currentQuery.toLowerCase());

            boolean matchesCategory = currentCategory.equals("All") ||
                    pkg.getCategory().toLowerCase().contains(currentCategory.toLowerCase()) ||
                    pkg.getCountry().equalsIgnoreCase(currentCategory);

            if (matchesQuery && matchesCategory) {
                displayedPackages.add(pkg);
            }
        }

        adapter.notifyDataSetChanged();

        if (displayedPackages.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            rvExplorePackages.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            rvExplorePackages.setVisibility(View.VISIBLE);
        }
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> {
            startActivity(new Intent(ExploreActivity.this, MainActivity.class));
            finish();
        });
        findViewById(R.id.navExplore).setOnClickListener(v -> {
            // Already explore
        });
        findViewById(R.id.navTrips).setOnClickListener(v -> {
            startActivity(new Intent(ExploreActivity.this, MyTripsActivity.class));
            finish();
        });
        findViewById(R.id.navWishlist).setOnClickListener(v -> {
            startActivity(new Intent(ExploreActivity.this, WishlistActivity.class));
            finish();
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            startActivity(new Intent(ExploreActivity.this, ProfileActivity.class));
            finish();
        });
    }

    @Override
    public void onItemClick(TravelPackage travelPackage) {
        Intent intent = new Intent(ExploreActivity.this, DetailActivity.class);
        intent.putExtra(Constants.EXTRA_PACKAGE, travelPackage);
        startActivity(intent);
    }

    @Override
    public void onWishlistClick(TravelPackage travelPackage) {
        Toast.makeText(this, "Added to Wishlist: " + travelPackage.getPackageName(), Toast.LENGTH_SHORT).show();
    }
}
