package com.example.bloodbank;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;

public class DonateBloodActivity extends AppCompatActivity {

    private Spinner bloodGroupSpinner;
    private TextInputEditText etLocation, etDate;
    private MaterialButton btnSubmitDonation;
    private DatabaseHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donate_blood);

        dbHelper = new DatabaseHelper(this);
        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        userEmail = preferences.getString("user_email", null);

        bloodGroupSpinner = findViewById(R.id.donateBloodSpinner);
        etLocation = findViewById(R.id.etDonateLocation);
        etDate = findViewById(R.id.etDonateDate);
        btnSubmitDonation = findViewById(R.id.btnSubmitDonation);

        etDate.setOnClickListener(v -> showDatePicker());

        btnSubmitDonation.setOnClickListener(v -> {
            String blood = bloodGroupSpinner.getSelectedItem().toString();
            String location = etLocation.getText().toString().trim();
            String date = etDate.getText().toString().trim();

            if (location.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.addDonation(userEmail, blood, date, location)) {
                Toast.makeText(this, "Donation Logged Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to log donation", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> etDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }
}