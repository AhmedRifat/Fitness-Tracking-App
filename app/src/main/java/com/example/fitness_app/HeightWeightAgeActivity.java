package com.example.fitness_app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.credentials.CredentialManager;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HeightWeightAgeActivity extends AppCompatActivity {


//    FirebaseAuth mAuth;
    private FirebaseAuth mAuth;
    private GoogleSignInClient signInClient;

    TextView heightLabel, weightLabel, ageLabel;
    Button btnHeight, btnWeight, btnAge;

//    private FirebaseAuth mAuth;
//    private GoogleSignInClient mGoogleSignInClient;
//    private static final int RC_SIGN_IN = 9001;

    private double userHeight = 0;
    private double userWeight = 0;
    private int userAge = 0;

    private DatabaseReference dbRef;
    private Button btnDone ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_height_weight_age);

        mAuth = FirebaseAuth.getInstance();
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.client_id))
                .requestEmail()
                .build();
        signInClient = GoogleSignIn.getClient(this, gso);

        heightLabel = findViewById(R.id.heightLabel);
        weightLabel = findViewById(R.id.weightLabel);
        ageLabel = findViewById(R.id.ageLabel);

        btnHeight = findViewById(R.id.btnHeight);
        btnWeight = findViewById(R.id.btnWeight);
        btnAge = findViewById(R.id.btnAge);

        SharedPreferences sp = getSharedPreferences("firstLogin", MODE_PRIVATE);


        String id = sp.getString("id", "");
        boolean flag = sp.getBoolean("isFirstLogin", false);
        boolean edit = sp.getBoolean("isEditable", true);
        if(id.equals(mAuth.getCurrentUser().getUid()) && flag && !edit){
            Intent i = new Intent(HeightWeightAgeActivity.this, DashboardActivity.class);
            startActivity(i);
            finishAffinity();
        }

        checkInRemote();

        btnDone = findViewById(R.id.btnDone);

        btnDone.setOnClickListener(v -> {
            if ((userHeight == 0) || (userWeight == 0) || (userAge == 0)) {
                Toast.makeText(HeightWeightAgeActivity.this, "Please enter all info!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save to SQLite
            HealthTrackerDB db = new HealthTrackerDB(HeightWeightAgeActivity.this);
            String today = getCurrentDate();
            FirebaseUser user = mAuth.getCurrentUser();
//            if(userID.isEmpty()){
////                String log_id = today + System.nanoTime();
//                db.insertHealthLog(userID, today, 0, 0, 0, 0, userHeight, userWeight, userAge);
//            }else{
//                db.insertHealthLog(userID, today, 0, 0, 0, 0, userHeight, userWeight, userAge);
//            }

            db.insertHealthLog(user.getUid(), today, 0, 0, 0, 0, userHeight, userWeight, userAge);

            System.out.println("Inserted!");
            saveUserData();

            SharedPreferences.Editor e = sp.edit();

            e.putBoolean("isFirstLogin", true);
            e.putBoolean("isEditable", false);
            e.putString("id", mAuth.getCurrentUser().getUid());
            e.apply();

            SharedPreferences sharedPreferences = getSharedPreferences("userDataPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();

            editor.putFloat("weight", (float) userWeight);
            editor.putInt("height", (int) userHeight);
            editor.putInt("age", (int) userAge);


            editor.apply();
            // Go to Dashboard
            Intent i = new Intent(HeightWeightAgeActivity.this, DashboardActivity.class);
            startActivity(i);
            finishAffinity();
        });


        btnHeight.setOnClickListener(v -> {
            HeightPickerDialogFragment dialog = new HeightPickerDialogFragment();
            dialog.setHeightPickerListener((feet, inches) -> {
                String height = feet + " ft " + inches + " in";
                heightLabel.setText("Height: " + height);
                userHeight = feet * 12 *2.54 + inches *2.54;
            });
            dialog.show(getSupportFragmentManager(), "HeightDialog");
        });

        btnWeight.setOnClickListener(v -> {
            WeightPickerDialogFragment dialog = new WeightPickerDialogFragment();
            dialog.setWeightListener(weight -> {
                weightLabel.setText("Weight: " + weight + " kg");
                userWeight = weight;
            });

            dialog.show(getSupportFragmentManager(), "WeightDialog");

        });

        btnAge.setOnClickListener(v -> {
            AgePickerDialogFragment dialog = new AgePickerDialogFragment();
            dialog.setAgeListener(age -> {
                ageLabel.setText("Age: " + age + " years");
                userAge = age;
            });

            dialog.show(getSupportFragmentManager(), "AgeDialog");
        });

    }
    private void checkInRemote(){
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;
        DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("users").child(user.getUid());
        dbRef.get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()){
                    boolean hasAge = dataSnapshot.hasChild("age");
                    boolean hasHeight = dataSnapshot.hasChild("height");
                    boolean hasWeight = dataSnapshot.hasChild("weight");

                    if(hasAge && hasHeight && hasWeight){
                        double cm = Double.parseDouble(dataSnapshot.child("height").getValue().toString());
                        userHeight = cm;
                        userWeight = Double.parseDouble(dataSnapshot.child("weight").getValue().toString());
                        userAge = Integer.parseInt(dataSnapshot.child("age").getValue().toString());
                        double inches = cm * 0.3937;
                        int feet = (int) (inches / 12);
                        int remainingInches = (int) (Math.ceil(inches) % 12);

                        heightLabel.setText("Height: " + feet + " ft " + remainingInches + " in");
                        weightLabel.setText("Weight: " + (int)userWeight + " kg");
                        ageLabel.setText("Age: " + userAge + " years");
                    }
                }
            }
        });
    }
    private void saveUserData(){
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) return;
        UserInfo profile = new UserInfo(""+userHeight, ""+userWeight, ""+userAge);
        DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("users").child(user.getUid());
        dbRef.get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()){
                    boolean hasAge = dataSnapshot.hasChild("age");
                    boolean hasHeight = dataSnapshot.hasChild("height");
                    boolean hasWeight = dataSnapshot.hasChild("weight");

                    if(hasAge && hasHeight && hasWeight){
                        dbRef.child("age").setValue(profile.age);
                        dbRef.child("height").setValue(profile.height);
                        dbRef.child("weight").setValue(profile.weight);
                    }
                }
                else{
                    dbRef.setValue(profile)
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {
                                    Toast.makeText(HeightWeightAgeActivity.this, "Data Saved", Toast.LENGTH_SHORT).show();
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(HeightWeightAgeActivity.this, "Error", Toast.LENGTH_SHORT).show();
                                }
                            });
                }
            }
        });
    }
    private String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }

    private int safeGetInt(Cursor c, String col) {
        int index = c.getColumnIndex(col);
        return index != -1 ? c.getInt(index) : 0;
    }

    private double safeGetDouble(Cursor c, String col) {
        int index = c.getColumnIndex(col);
        return index != -1 ? c.getDouble(index) : 0;
    }

}