package com.example.bloodbank;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ViewRequestsActivity extends AppCompatActivity {

    private RecyclerView rvViewRequests;
    private RequestAdapter requestAdapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_requests);

        dbHelper = new DatabaseHelper(this);
        rvViewRequests = findViewById(R.id.rvViewRequests);
        rvViewRequests.setLayoutManager(new LinearLayoutManager(this));
        requestAdapter = new RequestAdapter();
        rvViewRequests.setAdapter(requestAdapter);

        loadRequests();
    }

    private void loadRequests() {
        Cursor cursor = dbHelper.getAllRequests();
        List<BloodRequest> requestList = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("requesterName"));
                String blood = cursor.getString(cursor.getColumnIndexOrThrow("bloodGroup"));
                int units = cursor.getInt(cursor.getColumnIndexOrThrow("unitsNeeded"));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow("contactInfo"));
                requestList.add(new BloodRequest(name, blood, units, contact));
            } while (cursor.moveToNext());
            cursor.close();
        }
        requestAdapter.setRequests(requestList);
    }
}