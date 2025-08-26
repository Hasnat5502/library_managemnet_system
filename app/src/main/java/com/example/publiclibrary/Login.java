package com.example.publiclibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Declare EditTexts and Buttons
        EditText email = findViewById(R.id.txtloginemail);
        EditText password = findViewById(R.id.txtloginpassword);
        Button btnLogin = findViewById(R.id.btnlogin);
        Button btnAdminLogin = findViewById(R.id.btnadminlogin); // Admin login button

        // Normal User Login
        btnLogin.setOnClickListener(v -> {
            String Email = email.getText().toString().trim();
            String Password = password.getText().toString().trim();

            if (!Email.isEmpty() && !Password.isEmpty()) {
                try (DbHelper dbHelper = new DbHelper(Login.this)) {
                    if (dbHelper.loginUser(Email, Password)) {
                        Toast.makeText(Login.this, "Login successful!", Toast.LENGTH_SHORT).show();

                        // Pass user type as student
                        Intent intent = new Intent(Login.this, Home.class);
                        intent.putExtra("userType", "student");
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(Login.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Log.e("LoginActivity", "DB Error occurred", e);
                }
            } else {
                Toast.makeText(Login.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });

        // Admin Login Redirect
        btnAdminLogin.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, AdminLogin.class);
            startActivity(intent);
        });

        // Navigate to Register
        TextView Register = findViewById(R.id.btnswapregister);
        Register.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, Register.class);
            startActivity(intent);
        });

        // Handle edge insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
