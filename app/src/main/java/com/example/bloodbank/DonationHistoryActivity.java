package com.example.bloodbank;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class DonationHistoryActivity extends AppCompatActivity {

    private HistoryAdapter adapter;
    private TextView tvNoHistory;
    private DatabaseHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation_history);

        dbHelper = new DatabaseHelper(this);
        userEmail = getIntent().getStringExtra("USER_EMAIL");

        RecyclerView rvHistory = findViewById(R.id.rvDonationHistory);
        tvNoHistory = findViewById(R.id.tvNoHistory);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistoryAdapter();
        rvHistory.setAdapter(adapter);

        findViewById(R.id.fabAddDonation).setOnClickListener(v -> showAddDonationDialog());

        loadHistory();
    }

    private void showAddDonationDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_donation, null);
        TextInputEditText etDate = view.findViewById(R.id.etDialogDate);
        TextInputEditText etLocation = view.findViewById(R.id.etDialogLocation);

        new AlertDialog.Builder(this)
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String date = etDate.getText().toString().trim();
                    String loc = etLocation.getText().toString().trim();
                    if (!date.isEmpty() && !loc.isEmpty()) {
                        // Fixed: Added the missing 4th argument (blood group)
                        dbHelper.addDonation(userEmail, "Not Specified", date, loc);
                        loadHistory();
                    } else {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void loadHistory() {
        Cursor cursor = dbHelper.getDonationHistory(userEmail);
        List<Donation> list = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                list.add(new Donation(cursor.getString(cursor.getColumnIndexOrThrow("donationDate")),
                        cursor.getString(cursor.getColumnIndexOrThrow("location"))));
            } while (cursor.moveToNext());
            cursor.close();
        }
        tvNoHistory.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        adapter.setDonations(list);
    }
}