package com.example.legalnect.Utils;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.legalnect.R;
import com.example.legalnect.Onboardings.LawyerOnboardActivity;
import com.google.firebase.auth.*;
import com.google.firebase.firestore.*;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    LinearLayout tvSignIn, tvSignUp;
    EditText etName, etEmail, etPhone, etPassword, etConfirmPassword;
    Spinner spinnerRole;
    RadioGroup rgGender;
    Button btnRegister;
    ProgressBar progressBar;
    ImageView ivTogglePassword, ivToggleConfirmPassword;

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    boolean isPasswordVisible = false;
    boolean isConfirmPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        spinnerRole = findViewById(R.id.spinnerRole);
        rgGender = findViewById(R.id.rgGender);
        btnRegister = findViewById(R.id.btnRegister);
        progressBar = findViewById(R.id.progressBar);
        tvSignIn = findViewById(R.id.tvSignIn);
        tvSignUp = findViewById(R.id.tvSignUp);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);
        ivToggleConfirmPassword = findViewById(R.id.ivToggleConfirm);

        // Navigation
        tvSignIn.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
        });
        tvSignUp.setOnClickListener(v ->
                Toast.makeText(this, "Already on this screen", Toast.LENGTH_SHORT).show()
        );

        // ✅ Role Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Choose Role", "user", "lawyer"}
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(adapter);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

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

        ivToggleConfirmPassword.setOnClickListener(v -> {
            if (isConfirmPasswordVisible) {
                etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                ivToggleConfirmPassword.setImageResource(R.drawable.ic_visibility_off);
                isConfirmPasswordVisible = false;
            } else {
                etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                ivToggleConfirmPassword.setImageResource(R.drawable.ic_visibility);
                isConfirmPasswordVisible = true;
            }
            etConfirmPassword.setSelection(etConfirmPassword.getText().length());
        });

        btnRegister.setOnClickListener(v -> attemptRegister());
    }

    private void attemptRegister() {
        final String name = etName.getText().toString().trim();
        final String email = etEmail.getText().toString().trim();
        final String phone = etPhone.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        final String confirmPassword = etConfirmPassword.getText().toString().trim();
        final String role = spinnerRole.getSelectedItem().toString().trim();

        // Gender
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = "";
        if (selectedGenderId != -1) {
            RadioButton selectedRadio = findViewById(selectedGenderId);
            gender = selectedRadio.getText().toString();
        }
        final String finalGender = gender;

        // Validation
        if (TextUtils.isEmpty(name) || !name.matches("^[a-zA-Z\\s]+$")) {
            etName.setError("Enter a valid name (only letters)");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(phone) || phone.length() != 10 || !phone.matches("\\d{10}") || phone.matches("(\\d)\\1{9}")) {
            etPhone.setError("Enter a valid 10-digit phone number");
            etPhone.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            etConfirmPassword.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(finalGender)) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return;
        }
        if ("Choose Role".equals(role)) {
            Toast.makeText(this, "Please select a role", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        // ✅ Check if email already exists
        mAuth.fetchSignInMethodsForEmail(email).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                boolean emailExists = !task.getResult().getSignInMethods().isEmpty();
                if (emailExists) {
                    progressBar.setVisibility(View.GONE);
                    btnRegister.setEnabled(true);
                    Toast.makeText(this, "Email already registered. Please login.", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, LoginActivity.class).putExtra("email", email));
                    finish();
                } else {
                    registerNewUser(name, email, phone, finalGender, role, password);
                }
            } else {
                progressBar.setVisibility(View.GONE);
                btnRegister.setEnabled(true);
                Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void registerNewUser(String name, String email, String phone, String gender, String role, String password) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(registerTask -> {
                    progressBar.setVisibility(View.GONE);
                    btnRegister.setEnabled(true);

                    if (registerTask.isSuccessful()) {
                        String uid = mAuth.getCurrentUser().getUid();

                        Map<String, Object> baseMap = new HashMap<>();
                        baseMap.put("name", name);
                        baseMap.put("email", email);
                        baseMap.put("phone", phone);
                        baseMap.put("gender", gender);
                        baseMap.put("role", role);
                        baseMap.put("createdAt", FieldValue.serverTimestamp());

                        if ("user".equals(role)) {
                            db.collection("users").document(uid).set(baseMap)
                                    .addOnSuccessListener(aVoid -> {
                                        Toast.makeText(this, "Registered successfully as User", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(this, LawyerOnboardActivity.class));
                                        finish();
                                    })
                                    .addOnFailureListener(e ->
                                            Toast.makeText(this, "DB error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                                    );
                        } else {
                            baseMap.put("advanceInfoCompleted", false);
                            baseMap.put("verificationStatus", "not_submitted");

                            db.collection("lawyers").document(uid).set(baseMap)
                                    .addOnSuccessListener(aVoid -> {
                                        Toast.makeText(this, "Registered successfully. Please complete lawyer profile.", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(this, Adv_RegisterActivity.class));
                                        finish();
                                    })
                                    .addOnFailureListener(e ->
                                            Toast.makeText(this, "DB error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                                    );
                        }

                    } else {
                        Toast.makeText(this, registerTask.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
