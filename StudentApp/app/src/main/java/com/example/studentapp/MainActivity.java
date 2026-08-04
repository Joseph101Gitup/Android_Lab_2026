package com.example.studentapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etMobileNumber;
    private RadioGroup rgDepartment, rgGender;
    private CheckBox cbAIML, cbCloud, cbShipTech, cbAutoCAD;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind Views
        etStudentName = findViewById(R.id.etStudentName);
        etMobileNumber = findViewById(R.id.etMobileNumber);
        rgDepartment = findViewById(R.id.rgDepartment);
        rgGender = findViewById(R.id.rgGender);

        cbAIML = findViewById(R.id.cbAIML);
        cbCloud = findViewById(R.id.cbCloud);
        cbShipTech = findViewById(R.id.cbShipTech);
        cbAutoCAD = findViewById(R.id.cbAutoCAD);

        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etStudentName.getText().toString().trim();
                String mobile = etMobileNumber.getText().toString().trim();

                // 1. Get selected Department
                int selectedDeptId = rgDepartment.getCheckedRadioButtonId();
                String department = "";
                if (selectedDeptId != -1) {
                    RadioButton rbDept = findViewById(selectedDeptId);
                    department = rbDept.getText().toString();
                }

                // 2. Get selected Gender
                int selectedGenderId = rgGender.getCheckedRadioButtonId();
                String gender = "";
                if (selectedGenderId != -1) {
                    RadioButton rbGender = findViewById(selectedGenderId);
                    gender = rbGender.getText().toString();
                }

                // 3. Get checked courses
                ArrayList<String> preferredCourses = new ArrayList<>();
                if (cbAIML.isChecked()) preferredCourses.add("AIML");
                if (cbCloud.isChecked()) preferredCourses.add("Cloud");
                if (cbShipTech.isChecked()) preferredCourses.add("Ship Technology");
                if (cbAutoCAD.isChecked()) preferredCourses.add("AutoCAD");

                // Basic Form Validation
                if (name.isEmpty() || mobile.isEmpty() || department.isEmpty() || gender.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please complete all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Intent to package and send data to DisplayActivity
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("STUDENT_NAME", name);
                intent.putExtra("DEPARTMENT", department);
                intent.putExtra("GENDER", gender);
                intent.putExtra("MOBILE", mobile);
                intent.putStringArrayListExtra("COURSES", preferredCourses);

                startActivity(intent);
            }
        });
    }
}