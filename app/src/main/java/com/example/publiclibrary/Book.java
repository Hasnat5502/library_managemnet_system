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

public class Book extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book);

        // Get userType from intent (default to student if null)
        String receivedUserType = getIntent().getStringExtra("userType");
        final String userType = (receivedUserType == null) ? "student" : receivedUserType;

        // Get views
        FrameLayout addBookContainer = findViewById(R.id.addBookContainer);
        Button addbook = findViewById(R.id.btnaddbookformdetailsscreen);
        Button viewbook = findViewById(R.id.btnviewbookfromdetailsscreen);
        Button home = findViewById(R.id.btnhome);
        Button store = findViewById(R.id.btnstore);

        // Hide the full add book block if the user is a student
        if (!userType.equals("admin")) {
            addBookContainer.setVisibility(View.GONE);
        }

        // Button listeners
        addbook.setOnClickListener(v -> {
            Intent intent = new Intent(Book.this, AddBook.class);
            intent.putExtra("userType", userType); // Optional: pass to next activity if needed
            startActivity(intent);
        });

        viewbook.setOnClickListener(v -> {
            Intent intent = new Intent(Book.this, ViewBook.class);
            intent.putExtra("userType", userType);
            startActivity(intent);
        });

        home.setOnClickListener(v -> {
            Intent intent = new Intent(Book.this, Home.class);
            intent.putExtra("userType", userType);
            startActivity(intent);
        });

        store.setOnClickListener(v -> {
            Intent intent = new Intent(Book.this, ViewBook.class);
            intent.putExtra("userType", userType);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
