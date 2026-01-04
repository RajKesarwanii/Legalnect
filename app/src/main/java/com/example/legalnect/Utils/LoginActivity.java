package com.example.legalnect.Utils;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.legalnect.Lawyers.LawyerDashboardActivity;
import com.example.legalnect.R;
import com.example.legalnect.Users.UserDashboardActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;

public class LoginActivity extends AppCompatActivity {

    LinearLayout tvSignIn, tvSignUp;
    EditText etEmail, etPassword;
    Button btnLogin;
    ProgressBar progressBar;
    //visibility check
    ImageView ivTogglePassword;
    boolean isPasswordVisible = false;
    boolean isConfirmPasswordVisible = false;
//-----------------------------------------------------------
    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // UI refs
        tvSignIn = findViewById(R.id.tvSignIn);
        tvSignUp = findViewById(R.id.tvSignUp);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Sign Up → go to RegisterActivity
        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Already on login screen
        tvSignIn.setOnClickListener(v ->
                Toast.makeText(LoginActivity.this, "Already on this screen", Toast.LENGTH_SHORT).show()
        );

        // Login button
        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void attemptLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnLogin.setEnabled(false);

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    btnLogin.setEnabled(true);

                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user == null) {
                            Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        String uid = user.getUid();

                        // 🔍 Fetch user role (user/lawyer) from Firestore
                        db.collection("users").document(uid).get()
                                .addOnSuccessListener(userDoc -> {
                                    if (userDoc.exists()) {
                                        // Normal user → go to dashboard
                                        startActivity(new Intent(LoginActivity.this, UserDashboardActivity.class));
                                        finish();
                                    } else {
                                        // Check in lawyers collection
                                        db.collection("lawyers").document(uid).get()
                                                .addOnSuccessListener(lawyerDoc -> {
                                                    if (lawyerDoc.exists()) {
                                                        String status = lawyerDoc.getString("verificationStatus");
                                                        Boolean advanceCompleted = lawyerDoc.getBoolean("advanceInfoCompleted");

                                                        if (advanceCompleted != null && advanceCompleted) {
                                                            // Lawyer completed profile → go to dashboard
                                                            startActivity(new Intent(LoginActivity.this, LawyerDashboardActivity.class));
                                                            finish();
                                                        } else {
                                                            // Lawyer still needs to complete info → go to Adv_RegisterActivity
                                                            startActivity(new Intent(LoginActivity.this, Adv_RegisterActivity.class));
                                                            finish();
                                                        }

                                                    } else {
                                                        Toast.makeText(LoginActivity.this, "User record not found", Toast.LENGTH_SHORT).show();
                                                    }
                                                });
                                    }
                                });

                    } else {
                        Exception e = task.getException();
                        String msg = e != null ? e.getMessage() : "Login failed";
                        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                    }
                });
        // Toggle Password Visibility
        ivTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.ic_visibility_off);
                isPasswordVisible = false;
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.ic_visibility);
                isPasswordVisible = true;
            }
            etPassword.setSelection(etPassword.getText().length()); // keep cursor at end
        });
    }
}
