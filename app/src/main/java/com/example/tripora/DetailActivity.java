package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.example.tripora.models.TravelPackage;
import com.example.tripora.utils.Constants;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private TravelPackage travelPackage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        travelPackage = (TravelPackage) getIntent().getSerializableExtra(Constants.EXTRA_PACKAGE);
        if (travelPackage == null) {
            Toast.makeText(this, "Package details not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        ImageView ivDetailImage = findViewById(R.id.ivDetailImage);
        TextView tvDetailCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDetailRating = findViewById(R.id.tvDetailRating);
        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailCountry = findViewById(R.id.tvDetailCountry);
        TextView tvDetailDuration = findViewById(R.id.tvDetailDuration);
        TextView tvDetailPrice = findViewById(R.id.tvDetailPrice);
        TextView tvDetailDescription = findViewById(R.id.tvDetailDescription);
        TextView tvDetailFacilities = findViewById(R.id.tvDetailFacilities);
        TextView tvDetailItinerary = findViewById(R.id.tvDetailItinerary);
        Button btnWishlistDetail = findViewById(R.id.btnWishlistDetail);
        Button btnBookNow = findViewById(R.id.btnBookNow);

        tvDetailCategory.setText(travelPackage.getCategory());
        tvDetailRating.setText(String.format(Locale.getDefault(), "%.1f", travelPackage.getRating()));
        tvDetailName.setText(travelPackage.getPackageName());
        tvDetailCountry.setText(String.format("%s, %s", travelPackage.getDestination(), travelPackage.getCountry()));
        tvDetailDuration.setText(travelPackage.getDuration());
        tvDetailPrice.setText(String.format(Locale.getDefault(), "$%.0f", travelPackage.getPrice()));
        tvDetailDescription.setText(travelPackage.getDescription());

        StringBuilder facilitiesBuilder = new StringBuilder();
        if (travelPackage.getFacilities() != null) {
            for (String fac : travelPackage.getFacilities()) {
                facilitiesBuilder.append("• ").append(fac).append("\n");
            }
        }
        tvDetailFacilities.setText(facilitiesBuilder.toString().trim());

        StringBuilder itineraryBuilder = new StringBuilder();
        if (travelPackage.getItinerary() != null) {
            for (String iti : travelPackage.getItinerary()) {
                itineraryBuilder.append(iti).append("\n\n");
            }
        }
        tvDetailItinerary.setText(itineraryBuilder.toString().trim());

        Glide.with(this)
                .load(travelPackage.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .centerCrop()
                .into(ivDetailImage);

        btnWishlistDetail.setOnClickListener(v -> {
            Toast.makeText(this, "Added to Wishlist: " + travelPackage.getPackageName(), Toast.LENGTH_SHORT).show();
        });

        btnBookNow.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, BookingActivity.class);
            intent.putExtra(Constants.EXTRA_PACKAGE, travelPackage);
            startActivity(intent);
        });
    }
}
