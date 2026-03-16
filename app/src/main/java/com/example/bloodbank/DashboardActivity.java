package com.example.bloodbank;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String userEmail = getIntent().getStringExtra("USER_EMAIL");

        MaterialCardView searchDonorsCard = findViewById(R.id.searchDonorsCard);
        MaterialCardView registerDonorCard = findViewById(R.id.cardRegisterDonor);
        MaterialCardView donateBloodCard = findViewById(R.id.donateBloodCard);
        MaterialCardView profileCard = findViewById(R.id.profileCard);
        MaterialCardView historyCard = findViewById(R.id.donationHistoryCard);
        
        searchDonorsCard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, SearchBloodActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        });

        registerDonorCard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, RegisterDonorActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        });

        donateBloodCard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, DonateBloodActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        });

        profileCard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        });

        historyCard.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, DonationHistoryActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        });
    }
}