package com.example.studentactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etRollNo, etDepartment;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI Elements
        etStudentName = findViewById(R.id.etStudentName);
        etRollNo = findViewById(R.id.etRollNo);
        etDepartment = findViewById(R.id.etDepartment);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Read text inputs from fields
                String name = etStudentName.getText().toString();
                String rollNo = etRollNo.getText().toString();
                String department = etDepartment.getText().toString();

                // Intent to change activity
                Intent intent = new Intent(MainActivity.this, SecondaryActivity.class);

                // Attach inputs to Intent using key-value pairs
                intent.putExtra("STUDENT_NAME", name);
                intent.putExtra("ROLL_NO", rollNo);
                intent.putExtra("DEPARTMENT", department);

                // Fire Intent
                startActivity(intent);
            }
        });
    }
}