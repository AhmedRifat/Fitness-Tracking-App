package com.example.fitness_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private GoogleSignInClient signInClient;
    private LinearLayout btnBmi, btnStep, btnWater, btnSleep, btnDashboard;
    private Button btnProfile;
    private ProgressBar pbStepsCount, pbCalorieBurn, pbWaterIntake;
    private TextView tvStep, tvCalorie, tvWater;
    private DatabaseReference dbRef;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnBmi = findViewById(R.id.btnBmi);
        btnStep = findViewById(R.id.btnStep);
        btnWater = findViewById(R.id.btnWater);
        btnSleep = findViewById(R.id.btnSleep);
        btnProfile = findViewById(R.id.btnProfile);

        tvStep = findViewById(R.id.tvStep);
        tvCalorie = findViewById(R.id.tvCalorie);
        tvWater = findViewById(R.id.tvWater);

        pbCalorieBurn = findViewById(R.id.pbCalorieBurn);
        pbStepsCount = findViewById(R.id.pbStepsCount);
        pbWaterIntake = findViewById(R.id.pbWaterIntake);

        mAuth = FirebaseAuth.getInstance();

        loadData();

        btnBmi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DashboardActivity.this, BmiActivity.class);
                startActivity(i);
            }
        });

        btnSleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DashboardActivity.this, SleepActivity.class);
                startActivity(i);
            }
        });

        btnStep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DashboardActivity.this, StepActivity.class);
                startActivity(i);
            }
        });

        btnWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DashboardActivity.this, WaterActivity.class);
                startActivity(i);
            }
        });
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DashboardActivity.this, ProfileActivity.class);
                startActivity(i);
                finishAffinity();
            }
        });

    }
    private void loadData(){
        long time = System.currentTimeMillis();
        SimpleDateFormat dt = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        String formatted_date = dt.format(new Date(time));

        dbRef = FirebaseDatabase.getInstance().getReference("users")
                .child(mAuth.getCurrentUser().getUid()).child("steps").child(formatted_date);


        dbRef.get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()){
                    double cal = Math.ceil(Integer.parseInt(dataSnapshot.getValue(String.class)) * 0.075);
                    pbCalorieBurn.setProgress(Math.min((int) cal, 4000));
                    pbStepsCount.setProgress(Math.min(Integer.parseInt(dataSnapshot.getValue(String.class)), 4000));
                    tvStep.setText(""+dataSnapshot.getValue(String.class));
                    tvCalorie.setText(""+(int)cal);
                }
            }
        });

        dbRef = FirebaseDatabase.getInstance().getReference("users")
                .child(mAuth.getCurrentUser().getUid()).child("water").child(formatted_date);

        dbRef.get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()){
                    pbWaterIntake.setProgress(3500);
                    tvWater.setText(""+3500);
                }
            }
        });
    }
}