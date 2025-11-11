package com.example.fitness_app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class ViewPagerScrollerActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_pager_scroller);

        viewPager = findViewById(R.id.viewPager);
        btnSkip = findViewById(R.id.btnSkip);

        ViewPagerAdapter adapter = new ViewPagerAdapter(ViewPagerScrollerActivity.this);
        viewPager.setAdapter(adapter);

        btnSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sp = getSharedPreferences("FirstTime", MODE_PRIVATE);
                SharedPreferences.Editor e = sp.edit();

                e.putBoolean("isFirstTime", true);
                e.apply();

                Intent i = new Intent(ViewPagerScrollerActivity.this, GoogleAuthenticationActivity.class);
                startActivity(i);
                finishAffinity();
            }
        });
    }
}