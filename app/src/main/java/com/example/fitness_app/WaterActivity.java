package com.example.fitness_app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WaterActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private DatabaseReference dbRef;
    private static final int NOTIFICATION_ID = 101;

    private static final String CHANNEL_ID = "my_channel_id";

    private Button btnIntake, btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water);

        btnIntake = findViewById(R.id.btnIntake);
        btnBack = findViewById(R.id.btnBack);

        mAuth = FirebaseAuth.getInstance();

        createNotificationChannel();

        SharedPreferences sharedPreferences = getSharedPreferences("userDataPrefs", MODE_PRIVATE);

        float userWeight = sharedPreferences.getFloat("weight", 0.0f);

        int userHeight = sharedPreferences.getInt("height", 0);
        int userAge = sharedPreferences.getInt("age", 0);

//        Float waterIntake = calculateWaterIntake(userWeight, userAge);

//        Pair p = calculateBMI(userWeight, userHeight, userAge);
//        System.out.println(p);

//        System.out.println(waterIntake);
//        System.out.println(userAge);
//        System.out.println(userWeight);
//        if(0 <= waterIntake){

        long time = System.currentTimeMillis();
        SimpleDateFormat dt = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        String formatted_date = dt.format(new Date(time));

        dbRef = FirebaseDatabase.getInstance().getReference("users").child(mAuth.getCurrentUser().getUid()).child("water").child(formatted_date);
        dbRef.get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()){

                }
                else{
                    NotificationCompat.Builder builder = new NotificationCompat.Builder(WaterActivity.this, CHANNEL_ID)
                            .setSmallIcon(R.drawable.ic_launcher_background)
                            .setContentTitle("Reminder for Water Intake")
                            .setContentText("Looks like you haven't took required water.")
                            .setPriority(NotificationCompat.PRIORITY_DEFAULT);
                    NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                    notificationManager.notify(NOTIFICATION_ID, builder.build());
                }
            }
        });
//        }


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(WaterActivity.this, DashboardActivity.class);
                startActivity(i);
                finish();
            }
        });

        btnIntake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Toast.makeText(WaterActivity.this, "Water Intaked Successfully", Toast.LENGTH_SHORT).show();
                dbRef = FirebaseDatabase.getInstance().getReference("users").child(mAuth.getCurrentUser().getUid()).child("water").child(formatted_date);

                dbRef.setValue(true).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        NotificationCompat.Builder builder = new NotificationCompat.Builder(WaterActivity.this, CHANNEL_ID)
                                .setSmallIcon(R.drawable.ic_launcher_background)
                                .setContentTitle("\uD83C\uDF89 Congratulations!")
                                .setContentText("You’ve successfully logged your water intake. Keep it up!")
                                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
                        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                        notificationManager.notify(NOTIFICATION_ID, builder.build());
                    }
                });
            }
        });

    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Water Reminder";
            String description = "Channel for water intake reminders";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }
//    public Float calculateWaterIntake(Float weightKg, int ageYears) {
//        int multiplier;
//
//        if (ageYears < 30) {
//            multiplier = 40;
//        } else if (ageYears <= 55) {
//            multiplier = 35;
//        } else {
//            multiplier = 30;
//        }
//
//        return weightKg * multiplier;  // returns ml/day
//    }
}