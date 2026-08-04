package com.example.studentapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvDisplayData = findViewById(R.id.tvDisplayData);

        // Extract values sent from MainActivity
        Intent intent = getIntent();
        String name = intent.getStringExtra("STUDENT_NAME");
        String department = intent.getStringExtra("DEPARTMENT");
        String gender = intent.getStringExtra("GENDER");
        String mobile = intent.getStringExtra("MOBILE");
        ArrayList<String> coursesList = intent.getStringArrayListExtra("COURSES");

        // Format courses list as a clean string sequence
        String coursesString = "None Selected";
        if (coursesList != null && !coursesList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < coursesList.size(); i++) {
                sb.append(coursesList.get(i));
                if (i < coursesList.size() - 1) {
                    sb.append(", ");
                }
            }
            coursesString = sb.toString();
        }

        // Build the display text block
        String displayText = "Student Name: " + name + "\n" +
                "Department: " + department + "\n" +
                "Gender: " + gender + "\n" +
                "Mobile: " + mobile + "\n" +
                "Preferred Courses: " + coursesString;

        tvDisplayData.setText(displayText);
    }
}