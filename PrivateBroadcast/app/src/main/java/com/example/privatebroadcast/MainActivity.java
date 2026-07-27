package com.example.privatebroadcast;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String MY_ACTION = "com.example.broadcastapp.MY_ACTION";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {

            Toast.makeText(this, "Button Clicked", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, MyReceiver.class);
            intent.setAction(MY_ACTION);
            intent.putExtra("message", "Hello from MainActivity");

            sendBroadcast(intent);
        });
    }
}