package com.example.bloodbank;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
// Firebase Imports
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class SignUpActivity extends AppCompatActivity {

    private TextInputEditText fullNameEditText, emailEditText, passwordEditText;
    private Spinner bloodGroupSpinner;
    private MaterialButton signUpButton;
    // Firebase Reference
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Firebase Initialize (users node)
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        fullNameEditText = findViewById(R.id.fullNameEditText);
        emailEditText = findViewById(R.id.signUpEmailEditText);
        passwordEditText = findViewById(R.id.signUpPasswordEditText);
        bloodGroupSpinner = findViewById(R.id.bloodGroupSpinner);
        signUpButton = findViewById(R.id.signUpButton);

        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = fullNameEditText.getText().toString().trim();
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();
                String bloodGroup = bloodGroupSpinner.getSelectedItem().toString();

                if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignUpActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 1. Firebase mein data save karne ka logic
                saveUserToFirebase(fullName, email, password, bloodGroup);
            }
        });
    }

    private void saveUserToFirebase(String name, String email, String password, String blood) {
        // Email se '.' hatana zaruri hai kyunki Firebase key mein '.' allow nahi karta
        String encodedEmail = email.replace(".", ",");

        // Data structure taiyar karein
        HashMap<String, Object> userMap = new HashMap<>();
        userMap.put("fullName", name);
        userMap.put("email", email);
        userMap.put("password", password);
        userMap.put("bloodGroup", blood);

        // Firebase mein save karein
        databaseReference.child(encodedEmail).setValue(userMap)
                .addOnSuccessListener(aVoid -> {
                    // Success: Session save karein aur Dashboard par jayein
                    SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);
                    preferences.edit().putString("user_email", email).apply();

                    Toast.makeText(SignUpActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
                    intent.putExtra("USER_EMAIL", email);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {
                    // Error: Connection check karein ya Rules check karein
                    Toast.makeText(SignUpActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
