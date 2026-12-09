package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tripora.utils.FirebaseManager;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName, tvProfileEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        Button btnLogout = findViewById(R.id.btnLogout);

        loadProfileData();

        btnLogout.setOnClickListener(v -> {
            try {
                FirebaseAuth auth = FirebaseAuth.getInstance();
                auth.signOut();
            } catch (Exception ignored) {
            }

            Toast.makeText(this, "Signed Out Successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        setupBottomNavigation();
    }

    private void loadProfileData() {
        try {
            FirebaseUser user = FirebaseManager.getAuth() != null ? FirebaseManager.getAuth().getCurrentUser() : null;
            if (user != null) {
                String email = user.getEmail() != null ? user.getEmail() : "john.doe@tripora.com";
                tvProfileEmail.setText(email);
                String name = email.substring(0, email.indexOf('@'));
                // Capitalize first letter
                if (!name.isEmpty()) {
                    name = name.substring(0, 1).toUpperCase() + name.substring(1);
                }
                tvProfileName.setText(name);
            } else {
                tvProfileName.setText("John Doe");
                tvProfileEmail.setText("john.doe@tripora.com");
            }
        } catch (Exception e) {
            tvProfileName.setText("John Doe");
            tvProfileEmail.setText("john.doe@tripora.com");
        }
    }

    private void setupBottomNavigation() {
        findViewById(R.id.navHome).setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, MainActivity.class));
            finish();
        });
        findViewById(R.id.navExplore).setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, ExploreActivity.class));
            finish();
        });
        findViewById(R.id.navTrips).setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, MyTripsActivity.class));
            finish();
        });
        findViewById(R.id.navWishlist).setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, WishlistActivity.class));
            finish();
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            // Already profile
        });
    }
}
