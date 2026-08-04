package com.example.sqliteexample;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etCourse;
    private Button btnAdd, btnView;
    private TextView tvDisplay;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etCourse = findViewById(R.id.etCourse);
        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        tvDisplay = findViewById(R.id.tvDisplay);

        dbHelper = new DBHelper(this);

        // Add Student
        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String course = etCourse.getText().toString().trim();

            if (name.isEmpty() || course.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = dbHelper.insertStudent(name, course);
                if (inserted) {
                    Toast.makeText(this, "Student Added Successfully!", Toast.LENGTH_SHORT).show();
                    etName.setText("");
                    etCourse.setText("");
                } else {
                    Toast.makeText(this, "Error Adding Student", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // View All Students
        btnView.setOnClickListener(v -> {
            Cursor cursor = dbHelper.getAllStudents();
            if (cursor.getCount() == 0) {
                tvDisplay.setText("No student records found.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            while (cursor.moveToNext()) {
                sb.append("ID: ").append(cursor.getInt(0))
                        .append("\nName: ").append(cursor.getString(1))
                        .append("\nCourse: ").append(cursor.getString(2))
                        .append("\n---------------------\n");
            }
            cursor.close();
            tvDisplay.setText(sb.toString());
        });
    }
}