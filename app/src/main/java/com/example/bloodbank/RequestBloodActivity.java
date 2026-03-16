package com.example.bloodbank;

import android.os.Bundle;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RequestBloodActivity extends AppCompatActivity {

    private TextInputEditText reqName, reqContact, reqUnits;
    private Spinner reqBloodSpinner;
    private MaterialButton btnSubmitRequest;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_blood);

        dbHelper = new DatabaseHelper(this);

        reqName = findViewById(R.id.reqName);
        reqContact = findViewById(R.id.reqContact);
        reqUnits = findViewById(R.id.reqUnits);
        reqBloodSpinner = findViewById(R.id.reqBloodSpinner);
        btnSubmitRequest = findViewById(R.id.btnSubmitRequest);

        btnSubmitRequest.setOnClickListener(v -> {
            String name = reqName.getText().toString().trim();
            String contact = reqContact.getText().toString().trim();
            String unitsStr = reqUnits.getText().toString().trim();
            String blood = reqBloodSpinner.getSelectedItem().toString();

            if (name.isEmpty() || contact.isEmpty() || unitsStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int units = Integer.parseInt(unitsStr);
            boolean success = dbHelper.insertRequest(name, blood, units, contact);

            if (success) {
                Toast.makeText(this, "Emergency Request Submitted!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to submit request", Toast.LENGTH_SHORT).show();
            }
        });
    }
}