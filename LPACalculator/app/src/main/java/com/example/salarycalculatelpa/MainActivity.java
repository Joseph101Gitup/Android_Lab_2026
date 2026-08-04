package com.example.salarycalculatelpa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEmpName, etDesignation, etBasicSalary;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmpName = findViewById(R.id.etEmpName);
        etDesignation = findViewById(R.id.etDesignation);
        etBasicSalary = findViewById(R.id.etBasicSalary);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etEmpName.getText().toString().trim();
                String designation = etDesignation.getText().toString().trim();
                String salaryStr = etBasicSalary.getText().toString().trim();

                // Validation check to verify inputs aren't empty
                if (name.isEmpty() || designation.isEmpty() || salaryStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Mathematical processing for LPA Calculation
                double monthlySalary = Double.parseDouble(salaryStr);
                double annualSalary = monthlySalary * 12;
                double lpa = annualSalary / 100000.0; // Converts total annual amount to Lakhs

                // Forwarding data payload using Intent bundle
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("EMP_NAME", name);
                intent.putExtra("EMP_DESIG", designation);
                intent.putExtra("EMP_BASIC", monthlySalary);
                intent.putExtra("EMP_LPA", lpa);

                startActivity(intent);
            }
        });
    }
}