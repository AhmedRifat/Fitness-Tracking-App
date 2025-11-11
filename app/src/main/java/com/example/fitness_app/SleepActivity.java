package com.example.fitness_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class SleepActivity extends AppCompatActivity {

    private SleepThread sleepThread;
    private TextView tvSleepTime;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sleep);

        tvSleepTime = findViewById(R.id.tvSleepTime);
        btnBack = findViewById(R.id.btnBack);

        sleepThread = new SleepThread(sleepDurationMillis -> {
            runOnUiThread(() -> {
                String formattedTime = formatMillisToHMS(sleepDurationMillis);
                tvSleepTime.setText("Final Sleep Time: " + formattedTime);
            });
        });
        Button st = findViewById(R.id.btnStartSleep);
        st.setOnClickListener(v -> {
            onStartSleepClicked(tvSleepTime);
        });

        Button en = findViewById(R.id.btnStopSleep);
        en.setOnClickListener(v -> {
            onStopSleepClicked(tvSleepTime);
        });

        btnBack.setOnClickListener(v -> {
            Intent i = new Intent(SleepActivity.this, DashboardActivity.class);
            startActivity(i);
            finish();
        });

    }

    private String formatMillisToHMS(long millis) {
        int seconds = (int) (millis / 1000) % 60;
        int minutes = (int) ((millis / (1000 * 60)) % 60);
        int hours = (int) (millis / (1000 * 60 * 60));
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds);
    }

    public void onStartSleepClicked(View view) {
        sleepThread.startTracking();
    }

    public void onStopSleepClicked(View view) {
        sleepThread.stopTracking();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        sleepThread.stopTracking();
    }
}