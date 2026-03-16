package com.example.bloodbank;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterDonorActivity extends AppCompatActivity {

    private TextInputEditText etName, etLocation, etPhone;
    private Spinner bloodSpinner;
    private MaterialButton btnRegister;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_donor);

        dbHelper = new DatabaseHelper(this);

        etName = findViewById(R.id.etRegisterName);
        etLocation = findViewById(R.id.etRegisterLocation);
        etPhone = findViewById(R.id.etRegisterPhone);
        bloodSpinner = findViewById(R.id.registerBloodSpinner);
        btnRegister = findViewById(R.id.btnRegisterDonor);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String location = etLocation.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String bloodGroup = bloodSpinner.getSelectedItem().toString();

                if (name.isEmpty() || location.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(RegisterDonorActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isInserted = dbHelper.addDonor(name, bloodGroup, location, phone);
                if (isInserted) {
                    Toast.makeText(RegisterDonorActivity.this, "Donor Registered Successfully!", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(RegisterDonorActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}