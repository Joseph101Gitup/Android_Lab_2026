package com.example.salarycalculatelpa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    private TextView tvResName, tvResDesignation, tvResBasic, tvResLPA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvResName = findViewById(R.id.tvResName);
        tvResDesignation = findViewById(R.id.tvResDesignation);
        tvResBasic = findViewById(R.id.tvResBasic);
        tvResLPA = findViewById(R.id.tvResLPA);

        // Fetch Bundle Elements
        Intent intent = getIntent();
        String name = intent.getStringExtra("EMP_NAME");
        String designation = intent.getStringExtra("EMP_DESIG");
        double basicSalary = intent.getDoubleExtra("EMP_BASIC", 0.0);
        double lpa = intent.getDoubleExtra("EMP_LPA", 0.0);

        // Render UI displays with numeric rounding rules applied
        tvResName.setText("Name: " + name);
        tvResDesignation.setText("Designation: " + designation);
        tvResBasic.setText(String.format(Locale.getDefault(), "Monthly Basic: ₹%.2f", basicSalary));
        tvResLPA.setText(String.format(Locale.getDefault(), "Calculated LPA: %.2f LPA", lpa));
    }
}