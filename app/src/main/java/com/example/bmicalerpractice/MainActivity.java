package com.example.bmicalerpractice;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edtWeight, edtHeight;
    Button btnCal;
    TextView tvResult;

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
        initview();
        initlistener();
    }
    private void initview() {
        edtWeight = findViewById(R.id.edt_weight);
        edtHeight = findViewById(R.id.edt_height);
        btnCal = findViewById(R.id.btn_cal);
        tvResult = findViewById(R.id.tv_result);
    }

    private double calculateBmi(double weightKg, double heightM) {
        return weightKg / (heightM * heightM);
    }
    private String getBodyType(double bmi) {
        if (bmi < 18.5) {
            return "体型偏瘦";
        } else if (bmi < 25) {
            return "体型正常";
        } else if (bmi < 30) {
            return "体型超重";
        } else {
            return "体型肥胖";
        }
    }
    private void initlistener() {
        btnCal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String weightStr = edtWeight.getText().toString().trim();
                String heightStr = edtHeight.getText().toString().trim();

                if (!weightStr.isEmpty() && !heightStr.isEmpty()) {
                    double weight;
                    double height;

                    try {
                        weight = Double.parseDouble(weightStr);
                        height = Double.parseDouble(heightStr) / 100;
                    } catch (NumberFormatException e) {
                        tvResult.setText(R.string.error_invalid_number);
                        return;
                    }
                    if (weight <= 0 || height <= 0) {
                        tvResult.setText(R.string.error_positive_required);
                        return;
                    }
                    double bmi = calculateBmi(weight, height);
                    String result = getBodyType(bmi);

                    String resultText = getString(R.string.bmi_result, bmi, result);
                    tvResult.setText(resultText);
                } else {
                    tvResult.setText(R.string.error_missing_input);
                }
            }
        });
    }
}