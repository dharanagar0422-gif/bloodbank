package com.example.bloodbank;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvBlood;
    private MaterialButton btnLogout;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dbHelper = new DatabaseHelper(this);

        tvName = findViewById(R.id.tvProfileName);
        tvEmail = findViewById(R.id.tvProfileEmail);
        tvBlood = findViewById(R.id.tvProfileBlood);
        btnLogout = findViewById(R.id.btnLogout);

        String userEmail = getIntent().getStringExtra("USER_EMAIL");

        if (userEmail != null) {
            loadUserProfile(userEmail);
        }

        btnLogout.setOnClickListener(v -> {
            SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
            Toast.makeText(this, "Logged Out Successfully", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadUserProfile(String email) {
        Cursor cursor = dbHelper.getUserDetails(email);
        if (cursor != null && cursor.moveToFirst()) {
            tvName.setText(cursor.getString(cursor.getColumnIndexOrThrow("fullName")));
            tvEmail.setText(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            tvBlood.setText(cursor.getString(cursor.getColumnIndexOrThrow("bloodGroup")));
            cursor.close();
        }
    }
}