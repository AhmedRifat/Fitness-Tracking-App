package com.example.fitness_app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.firebase.auth.FirebaseAuth;

public class ProfileActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private GoogleSignInClient signInClient;
    private Button btnSignOut, btnDashboard, btnEdit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();

        btnSignOut = findViewById(R.id.btnSignOut);
        btnDashboard = findViewById(R.id.btnDashboard);
        btnEdit = findViewById(R.id.btnEdit);


        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.client_id)) // Same as used in sign-in
                .requestEmail()
                .build();

        signInClient = GoogleSignIn.getClient(this, gso);

        btnSignOut.setOnClickListener(v -> signOut());

        btnDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ProfileActivity.this, DashboardActivity.class);
                startActivity(i);
                finishAffinity();
            }
        });
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sp = getSharedPreferences("firstLogin", MODE_PRIVATE);
                SharedPreferences.Editor e = sp.edit();

                e.putBoolean("isFirstLogin", false);
                e.putBoolean("isEditable", true);
                e.putString("id", mAuth.getCurrentUser().getUid());
                e.apply();

                Intent i = new Intent(ProfileActivity.this, HeightWeightAgeActivity.class);
                startActivity(i);
                finishAffinity();
            }
        });

    }
    private void signOut() {
        // Sign out from Firebase
        mAuth.signOut();

        // Sign out from Google
        signInClient.signOut().addOnCompleteListener(task -> {
            Toast.makeText(this, "Signed out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, GoogleAuthenticationActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
