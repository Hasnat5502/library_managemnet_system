package com.example.publiclibrary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {

    private String userType; // "admin" or "student"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Get user type passed from login or admin login
        userType = getIntent().getStringExtra("userType");
        if (userType == null) userType = "student"; // Default fallback

        // Buttons
        Button btnbook = findViewById(R.id.btnbook);
        Button member = findViewById(R.id.btnmember);
        FrameLayout memberContainer = findViewById(R.id.memberContainer); // Parent frame
        Button lend = findViewById(R.id.btnlendbook);
        Button returnbook = findViewById(R.id.btnreturn);
        Button home = findViewById(R.id.btnhome);
        Button store = findViewById(R.id.btnstore);

        // Hide entire Member section for students
        if (!userType.equals("admin")) {
            if (memberContainer != null) {
                memberContainer.setVisibility(View.GONE);
            } else {
                member.setVisibility(View.GONE); // fallback
            }
        }

        // Set button actions
        btnbook.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, Book.class);
            intent.putExtra("userType", userType);
            startActivity(intent);
        });

        member.setOnClickListener(v -> {
            startActivity(new Intent(Home.this, Member.class));
        });

        lend.setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ReservationActivity.class));
        });

        returnbook.setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ViewReservedBook.class));
        });

        home.setOnClickListener(v -> {
            Intent intent = getIntent();
            intent.putExtra("userType", userType);
            startActivity(intent);
        });

        store.setOnClickListener(v -> {
            startActivity(new Intent(Home.this, ViewBook.class));
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
