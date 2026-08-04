package com.example.studentactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondaryActivity extends AppCompatActivity {

    private TextView tvDisplayName, tvDisplayRollNo, tvDisplayDept;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondary);

        // Initialize UI Elements
        tvDisplayName = findViewById(R.id.tvDisplayName);
        tvDisplayRollNo = findViewById(R.id.tvDisplayRollNo);
        tvDisplayDept = findViewById(R.id.tvDisplayDept);

        // Retrieve the data Intent packet
        Intent intent = getIntent();
        String name = intent.getStringExtra("STUDENT_NAME");
        String rollNo = intent.getStringExtra("ROLL_NO");
        String department = intent.getStringExtra("DEPARTMENT");

        // Set the structured values to UI Views
        tvDisplayName.setText("Name: " + name);
        tvDisplayRollNo.setText("Roll No: " + rollNo);
        tvDisplayDept.setText("Department: " + department);
    }
}