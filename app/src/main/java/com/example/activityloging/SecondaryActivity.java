package com.example.activityloging;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondary);

        // Find the TextView from the XML layout
        TextView tvWelcomeMessage = findViewById(R.id.tvWelcomeMessage);

        // Retrieve the Intent that started this activity
        Intent intent = getIntent();

        // Extract the string message using the exact same key
        String message = intent.getStringExtra("WELCOME_MESSAGE");

        // If a message exists, display it; otherwise, use a default fallback
        if (message != null) {
            tvWelcomeMessage.setText(message);
        } else {
            tvWelcomeMessage.setText("Welcome!");
        }
    }
}