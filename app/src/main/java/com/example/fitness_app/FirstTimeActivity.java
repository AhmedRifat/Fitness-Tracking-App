package com.example.fitness_app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


public class FirstTimeActivity extends AppCompatActivity {

    private Button btnWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start_for_first_time);

        SharedPreferences sp = getSharedPreferences("FirstTime", MODE_PRIVATE);
        boolean flag = sp.getBoolean("isFirstTime", false);

        if(flag){
            Intent i = new Intent(FirstTimeActivity.this, GoogleAuthenticationActivity.class);
            startActivity(i);
            finishAffinity();
        }


        btnWelcome = findViewById(R.id.btnWelcome);

        btnWelcome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(FirstTimeActivity.this, ViewPagerScrollerActivity.class);
                startActivity(i);
                finishAffinity();
            }
        });

//        viewPager = findViewById(R.id.viewPager);
//        ViewPagerAdapter adapter = new ViewPagerAdapter(FirstTimeActivity.this);
//        viewPager.setAdapter(adapter);
//
//        <androidx.viewpager2.widget.ViewPager2
//        android:id="@+id/viewPager"
//        android:layout_width="match_parent"
//        android:layout_height="match_parent" />
    }

}
