package com.example.publiclibrary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminLogin extends AppCompatActivity {

    // Hardcoded admin credentials
    private static final String ADMIN_EMAIL = "admin@library.com";
    private static final String ADMIN_PASSWORD = "admin123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        // Get references to the input fields and button
        EditText adminEmail = findViewById(R.id.adminEmail);
        EditText adminPassword = findViewById(R.id.adminPassword);
        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);

        // Admin login button click handler
        btnAdminLogin.setOnClickListener(v -> {
            String email = adminEmail.getText().toString().trim();
            String password = adminPassword.getText().toString().trim();

            // Validate admin credentials
            if (email.equals(ADMIN_EMAIL) && password.equals(ADMIN_PASSWORD)) {
                Toast.makeText(AdminLogin.this, "Admin login successful", Toast.LENGTH_SHORT).show();

                // Pass "admin" as user type to Home activity
                Intent intent = new Intent(AdminLogin.this, Home.class);
                intent.putExtra("userType", "admin");
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(AdminLogin.this, "Invalid admin credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
