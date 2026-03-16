package com.example.bloodbank;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class SearchBloodActivity extends AppCompatActivity {

    private Spinner searchBloodSpinner;
    private MaterialButton searchButton;
    private RecyclerView donorRecyclerView;
    private DonorAdapter donorAdapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_blood);

        dbHelper = new DatabaseHelper(this);

        searchBloodSpinner = findViewById(R.id.searchBloodSpinner);
        searchButton = findViewById(R.id.searchButton);
        donorRecyclerView = findViewById(R.id.donorRecyclerView);

        donorRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        donorAdapter = new DonorAdapter();
        donorRecyclerView.setAdapter(donorAdapter);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedBlood = searchBloodSpinner.getSelectedItem().toString();
                searchDonors(selectedBlood);
            }
        });
    }

    private void searchDonors(String bloodGroup) {
        // Fetch data ONLY from donors_table (as requested in Phase 3)
        Cursor cursor = dbHelper.getAvailableDonors(bloodGroup);
        List<Donor> donors = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String fullName = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));
                donors.add(new Donor(fullName, bloodGroup, email, location, phone));
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (donors.isEmpty()) {
            Toast.makeText(this, "No available donors found for " + bloodGroup, Toast.LENGTH_SHORT).show();
        }
        
        donorAdapter.setDonors(donors);
    }
}