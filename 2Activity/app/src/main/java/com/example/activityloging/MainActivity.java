package com.example.activityloging;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the button from the XML layout
        Button btnOpenSecondActivity = findViewById(R.id.btnOpenSecondActivity);

        // Set up the click listener using a Java lambda expression
        btnOpenSecondActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an Intent to navigate from MainActivity to SecondActivity
                Intent intent = new Intent(MainActivity.this, SecondaryActivity.class);

//                // Attach the welcome message string as an "extra"
//                intent.putExtra("WELCOME_MESSAGE", "Hello! Welcome to the Second Activity! 🎉");

                // Start the second activity
                startActivity(intent);
            }
        });
    }
}