package com.example.fitness_app;

import android.Manifest;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StepActivity extends AppCompatActivity implements SensorEventListener{
    private TextView tvSteps;
    private ProgressBar outerProgressBar;
    private Button btnStart, btnStop, btnBack;

    private SensorManager sensorManager;
    private Sensor stepSensor;
    private boolean isSensorPresent = false;
    private float initialSteps = -1;
    private int totalSteps = 0;
    private final int STEP_GOAL = 4000;

    private FirebaseAuth mAuth;
    private DatabaseReference dbRef;

    private SharedPreferences sp;
    private boolean isCounting = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_step);

        tvSteps = findViewById(R.id.tvSteps);
        outerProgressBar = findViewById(R.id.outerProgressBar);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        btnBack = findViewById(R.id.btnBack);

        outerProgressBar.setMax(STEP_GOAL);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACTIVITY_RECOGNITION}, 100);
            }
        }

        mAuth = FirebaseAuth.getInstance();

        dbRef = FirebaseDatabase.getInstance().getReference("users")
                .child(mAuth.getCurrentUser().getUid());

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        sp = getSharedPreferences("stepPrefs", MODE_PRIVATE);
        isCounting = sp.getBoolean("isCounting", false);
        totalSteps = sp.getInt("steps", 0);
        initialSteps = sp.getFloat("initialSteps", -1);

        if (sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER) != null) {
            stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
            isSensorPresent = true;
        } else {
            tvSteps.setText("Step Counter not available");
            isSensorPresent = false;
        }

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(StepActivity.this)
                        .setTitle("Start Step Counting")
                        .setMessage("Are you sure you want to start counting steps?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                totalSteps = 0;
                                initialSteps = -1;
                                tvSteps.setText("0");
                                outerProgressBar.setProgress(0);
                                Toast.makeText(StepActivity.this,"Counting Started", Toast.LENGTH_SHORT).show();
                                isCounting = true;
                                SharedPreferences.Editor editor = sp.edit();
                                editor.putBoolean("isCounting", true);
                                editor.apply();
                                if (isSensorPresent) {
                                    sensorManager.registerListener(StepActivity.this, stepSensor, SensorManager.SENSOR_DELAY_UI);
                                }
                            }
                        })
                        .setNegativeButton("No", null)
                        .show();

            }
        });
        btnStop.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                new AlertDialog.Builder(StepActivity.this)
                    .setTitle("Confirm Stop")
                    .setMessage("Are you sure you want to stop counting steps?")
                    .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(StepActivity.this, "Counting Stopped", Toast.LENGTH_SHORT).show();
                            isCounting = false;
                            sensorManager.unregisterListener(StepActivity.this);
                            SharedPreferences.Editor editor = sp.edit();
                            editor.putBoolean("isCounting", false);
                            editor.putInt("steps", totalSteps);
                            editor.remove("initialSteps");
                            editor.apply();

                            saveUserData();
                            tvSteps.setText("0");
                            outerProgressBar.setProgress(0);
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();

                return true;
            }
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(StepActivity.this, DashboardActivity.class);
                startActivity(i);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isSensorPresent && isCounting) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
        }
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (isSensorPresent && isCounting) {
            sensorManager.unregisterListener(this);
        }
    }
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (initialSteps == -1) {
            initialSteps = event.values[0];
            SharedPreferences.Editor editor = sp.edit();
            editor.putFloat("initialSteps", initialSteps);
            editor.apply();
        }

        totalSteps = (int)(event.values[0] - initialSteps);

//        int progress = Math.min(totalSteps, STEP_GOAL);

        outerProgressBar.setProgress(Math.min(totalSteps, STEP_GOAL));
        // For example, inner progress could be some fraction or different metric, here half of outer

        tvSteps.setText(""+totalSteps);

    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not used here
    }


    private void saveUserData(){
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;

        long time = System.currentTimeMillis();
        SimpleDateFormat dt = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        String formatted_date = dt.format(new Date(time));

        dbRef = FirebaseDatabase.getInstance().getReference("users").child(user.getUid()).child("steps").child(formatted_date);
        dbRef.get().addOnSuccessListener(dataSnapshot -> {
            int stepsTot = 0;
            if(dataSnapshot.exists()){
                try {
                    stepsTot = Integer.parseInt(dataSnapshot.getValue(String.class));
                }
                catch (Exception e){}
                Toast.makeText(StepActivity.this, "Steps: " + totalSteps, Toast.LENGTH_SHORT).show();

                // If you want to add new steps:
                int updatedSteps = stepsTot + totalSteps;
                dbRef.setValue(""+updatedSteps);
            }
            else{
                dbRef.setValue(""+totalSteps)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(StepActivity.this, "Steps: " + totalSteps, Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(StepActivity.this, "Error", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
//        dbRef.setValue(totalSteps)
//                .addOnSuccessListener(new OnSuccessListener<Void>() {
//                    @Override
//                    public void onSuccess(Void unused) {
//                        Toast.makeText(StepActivity.this, "Data Saved", Toast.LENGTH_SHORT).show();
//                    }
//                })
//                .addOnFailureListener(new OnFailureListener() {
//                    @Override
//                    public void onFailure(@NonNull Exception e) {
//                        Toast.makeText(StepActivity.this, "Error", Toast.LENGTH_SHORT).show();
//                    }
//                });

    }
}