package com.example.radiobutton_checkbox;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgDepartments;
    private CheckBox cbAttending;
    private Button btnSubmit;
    private TextView txtFinalOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rgDepartments = findViewById(R.id.rgDepartments);
        cbAttending = findViewById(R.id.cbAttending);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtFinalOutput = findViewById(R.id.txtFinalOutput);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processData();
            }
        });
    }

    private void processData(){

        int selectedRadioId = rgDepartments.getCheckedRadioButtonId();
        String selectedDepartment = "";

        if (selectedRadioId != -1){
            RadioButton selectedRadioButton = findViewById(selectedRadioId);
            selectedDepartment = selectedRadioButton.getText().toString();
        } else {
            // Error handling if user forgets to pick a department
            Toast.makeText(this, "Please select a department", Toast.LENGTH_SHORT).show();
            return;
        }
        String attendanceStatus;
        if (cbAttending.isChecked()){
            attendanceStatus = "Confirmed (Attending)";
        }else {
            attendanceStatus = "Declined (Not Attending)";
        }

        String professionalSummary = "--- PROGRAM RSVP SUMMARY ---\n\n"+
                "Department:" + selectedDepartment + "\n" +
                "Status:"+ attendanceStatus + "\n\n" +
                "Thank you for updating your status!";

        txtFinalOutput.setText(professionalSummary);
    }
}