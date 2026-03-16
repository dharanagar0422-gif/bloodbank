package com.example.bloodbank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvTotalUsers, tvTotalDonors, tvTotalRequests;
    private MaterialButton btnViewDonors, btnLogout;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        dbHelper = new DatabaseHelper(this);

        tvTotalUsers = findViewById(R.id.tvTotalUsers);
        tvTotalDonors = findViewById(R.id.tvTotalDonors);
        tvTotalRequests = findViewById(R.id.tvTotalRequests);
        btnViewDonors = findViewById(R.id.btnViewAllDonors);
        btnLogout = findViewById(R.id.btnAdminLogout);

        loadStats();

        btnViewDonors.setOnClickListener(v -> {
            // For now, reuse SearchBloodActivity to view donors, 
            // or we could create a specific AdminViewDonorsActivity later.
            startActivity(new Intent(AdminDashboardActivity.this, SearchBloodActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, LoginActivity.class));
            finish();
            Toast.makeText(this, "Admin Logged Out", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadStats() {
        tvTotalUsers.setText(String.valueOf(dbHelper.getUsersCount()));
        tvTotalDonors.setText(String.valueOf(dbHelper.getDonorsCount()));
        tvTotalRequests.setText(String.valueOf(dbHelper.getRequestsCount()));
    }
}