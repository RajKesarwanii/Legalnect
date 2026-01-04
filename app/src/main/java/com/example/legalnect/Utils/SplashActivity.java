package com.example.legalnect.Utils;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.legalnect.Lawyers.LawyerDashboardActivity;
import com.example.legalnect.R;
import com.example.legalnect.Users.UserDashboardActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY_MS = 1800; // 1.8s

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);

        if (getSupportActionBar() != null) getSupportActionBar().hide();
        setContentView(R.layout.activity_splash);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        new Handler(Looper.getMainLooper()).postDelayed(this::checkLoginState, SPLASH_DELAY_MS);
    }

    private void checkLoginState() {
        FirebaseUser currentUser = mAuth.getCurrentUser();

        if (currentUser == null) {
            // Not logged in → go to login
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        } else {
            String uid = currentUser.getUid();

            // Step 1: check in "users"
            db.collection("users").document(uid).get()
                    .addOnSuccessListener(userDoc -> {
                        if (userDoc.exists()) {
                            // ✅ Normal user
                            startActivity(new Intent(SplashActivity.this, UserDashboardActivity.class));
                            finish();
                        } else {
                            // Step 2: check in "lawyers"
                            db.collection("lawyers").document(uid).get()
                                    .addOnSuccessListener(lawyerDoc -> {
                                        if (lawyerDoc.exists()) {
                                            Boolean advanceInfoCompleted = lawyerDoc.getBoolean("advanceInfoCompleted");
                                            String verificationStatus = lawyerDoc.getString("verificationStatus");

                                            if (advanceInfoCompleted == null || !advanceInfoCompleted) {
                                                startActivity(new Intent(SplashActivity.this, Adv_RegisterActivity.class));
                                            } else {
                                                if ("pending".equalsIgnoreCase(verificationStatus)) {
                                                    startActivity(new Intent(SplashActivity.this, PendingScreenActivity.class));
                                                } else if ("verified".equalsIgnoreCase(verificationStatus)) {
                                                    startActivity(new Intent(SplashActivity.this, LawyerDashboardActivity.class));
                                                } else {
                                                    // Default: rejected or not_submitted
                                                    startActivity(new Intent(SplashActivity.this, RejectedScreenActivity.class));
                                                }
                                            }
                                        } else {
                                            // No record → go to login
                                            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                                        }
                                        finish();
                                    })
                                    .addOnFailureListener(e -> {
                                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                                        finish();
                                    });
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                        finish();
                    });
        }
    }
}
