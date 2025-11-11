package com.example.fitness_app;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BmiActivity extends AppCompatActivity {

    private TextView tvBMIValue, tvBMIComment;

    private Button btnBack;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        tvBMIValue = findViewById(R.id.tvBmi);
        tvBMIComment = findViewById(R.id.tvComment);
        btnBack=findViewById(R.id.btnBack);

        SharedPreferences sharedPreferences = getSharedPreferences("userDataPrefs", MODE_PRIVATE);
        float userWeight = sharedPreferences.getFloat("weight", 0.0f);
        int userHeight = sharedPreferences.getInt("height", 0);
        int userAge = sharedPreferences.getInt("age", 0);

        Pair<Double, String> p = calculateBMI(userWeight, userHeight, userAge);

        tvBMIValue.setText("BMI: " + String.format( Locale.getDefault(), "%.1f", p.first));
        tvBMIComment.setText("Remarks: " + p.second);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(BmiActivity.this, DashboardActivity.class);
                startActivity(i);
                finish();
            }
        });
    }

    public static Pair<Double, String> calculateBMI(double weightKg, double height, int ageYears) {
        double heightM = height / 100.0;
        double bmiValue = weightKg / (heightM * heightM);
        double bmi = Math.round(bmiValue * 10.0) / 10.0;

        String category;
        if (ageYears < 20) {
            category = "Age <20: use BMI-for-age percentile (growth chart)";
        } else {
            if (bmi < 18.5) {
                category = "Underweight";
            } else if (bmi < 25.0) {
                category = "Normal (healthy) weight";
            } else if (bmi < 30.0) {
                category = "Overweight";
            } else {
                category = "Obese";
            }
        }

        return new Pair<>(bmi, category);
    }
}