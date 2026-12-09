package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripora.adapters.TravelPackageAdapter;
import com.example.tripora.models.TravelPackage;
import com.example.tripora.utils.Constants;
import com.example.tripora.utils.FirebaseManager;
import com.example.tripora.utils.SampleData;
import com.google.firebase.auth.FirebaseUser;

import java.util.List;

public class MainActivity extends AppCompatActivity implements TravelPackageAdapter.OnItemClickListener {

    private TextView tvWelcomeName;
    private RecyclerView rvPackages;
    private List<TravelPackage> packageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWelcomeName = findViewById(R.id.tvWelcomeName);
        rvPackages = findViewById(R.id.rvPackages);
        View searchBarLayout = findViewById(R.id.searchBarLayout);
        Button btnExploreBanner = findViewById(R.id.btnExploreBanner);
        TextView tvViewAll = findViewById(R.id.tvViewAll);

        loadUserData();

        rvPackages.setLayoutManager(new LinearLayoutManager(this));
        packageList = SampleData.getSamplePackages();
        TravelPackageAdapter adapter = new TravelPackageAdapter(this, packageList, this);
        rvPackages.setAdapter(adapter);

        searchBarLayout.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ExploreActivity.class));
        });

        btnExploreBanner.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ExploreActivity.class));
        });

        tvViewAll.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ExploreActivity.class));
        });

        setupBottomNavigation();
    }

    private void loadUserData() {
        try {
            FirebaseUser user = FirebaseManager.getAuth() != null ? FirebaseManager.getAuth().getCurrentUser() : null;
            if (user != null && user.getEmail() != null) {
                String email = user.getEmail();
                String name = email.substring(0, email.indexOf('@'));
                tvWelcomeName.setText("HELLO, " + name.toUpperCase());
            } else {
                tvWelcomeName.setText("TRIPORA LUXURY");
            }
        } catch (Exception e) {
            tvWelcomeName.setText("TRIPORA LUXURY");
        }
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> {
            // Already home
        });
        findViewById(R.id.navExplore).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ExploreActivity.class));
            finish();
        });
        findViewById(R.id.navTrips).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MyTripsActivity.class));
            finish();
        });
        findViewById(R.id.navWishlist).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, WishlistActivity.class));
            finish();
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
            finish();
        });
    }

    @Override
    public void onItemClick(TravelPackage travelPackage) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(Constants.EXTRA_PACKAGE, travelPackage);
        startActivity(intent);
    }

    @Override
    public void onWishlistClick(TravelPackage travelPackage) {
        Toast.makeText(this, "Added to Wishlist: " + travelPackage.getPackageName(), Toast.LENGTH_SHORT).show();
    }
}
