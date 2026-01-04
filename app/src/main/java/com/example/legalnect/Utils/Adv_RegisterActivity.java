package com.example.legalnect.Utils;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.legalnect.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Adv_RegisterActivity extends AppCompatActivity {

    Spinner spinnerSubRole, spinnerSpecialization;
    LinearLayout layoutStudent, layoutAdvocate;

    // Student fields
    EditText etCollege, etEnrollment, etYear;
    // Advocate fields
    EditText etBarId, etPracticeSince;

    Button btnSubmit;
    ProgressBar progressBar;

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adv_register);

        spinnerSubRole = findViewById(R.id.spinnerSubRole);
        layoutStudent = findViewById(R.id.layoutStudent);
        layoutAdvocate = findViewById(R.id.layoutAdvocate);

        // student controls
        etCollege = findViewById(R.id.etCollege);
        etEnrollment = findViewById(R.id.etEnrollment);
        etYear = findViewById(R.id.etYear);

        // advocate controls
        etBarId = findViewById(R.id.etBarId);
        etPracticeSince = findViewById(R.id.etPracticeSince);
        spinnerSpecialization = findViewById(R.id.spinnerSpecialization);

        btnSubmit = findViewById(R.id.btnSubmit);
        progressBar = findViewById(R.id.progressBar);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // spinner items for role
        spinnerSubRole.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Student (Consultant)", "Advocate (District)"}));

        // spinner items for specialization
        spinnerSpecialization.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Civil", "Criminal", "Family", "Corporate", "Cyber", "Property"}));

        spinnerSubRole.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String sel = parent.getItemAtPosition(position).toString();
                if (sel.contains("Student")) {
                    layoutStudent.setVisibility(View.VISIBLE);
                    layoutAdvocate.setVisibility(View.GONE);
                } else {
                    layoutStudent.setVisibility(View.GONE);
                    layoutAdvocate.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnSubmit.setOnClickListener(v -> submitAdvanceInfo());
    }

    private void submitAdvanceInfo() {
        String uid = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;
        if (uid == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        String subRole = spinnerSubRole.getSelectedItem().toString();
        Map<String, Object> updateMap = new HashMap<>();
        updateMap.put("subRole", subRole.contains("Student") ? "student" : "advocate");
        updateMap.put("advanceInfoCompleted", true);
        updateMap.put("verificationStatus", "pending");

        // fill subrole fields
        if (subRole.contains("Student")) {
            String college = etCollege.getText().toString().trim();
            String enrollment = etEnrollment.getText().toString().trim();
            String year = etYear.getText().toString().trim();
            if (college.isEmpty() || enrollment.isEmpty()) {
                Toast.makeText(this, "Please fill required student fields", Toast.LENGTH_SHORT).show();
                return;
            }
            updateMap.put("collegeName", college);
            updateMap.put("enrollmentNo", enrollment);
            updateMap.put("yearOfStudy", year);

        } else { // Advocate
            String barId = etBarId.getText().toString().trim();
            if (barId.isEmpty()) {
                Toast.makeText(this, "Please enter Bar Council ID", Toast.LENGTH_SHORT).show();
                return;
            }
            updateMap.put("barCouncilId", barId);
            updateMap.put("practiceSince", etPracticeSince.getText().toString().trim());

            // ✅ Add specialization field
            String specialization = spinnerSpecialization.getSelectedItem().toString();
            updateMap.put("specialization", specialization.toLowerCase());
        }

        progressBar.setVisibility(View.VISIBLE);
        btnSubmit.setEnabled(false);

        db.collection("lawyers").document(uid)
                .update(updateMap)
                .addOnSuccessListener(aVoid -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Advance info submitted. Waiting for verification.", Toast.LENGTH_LONG).show();
                    startActivity(new android.content.Intent(Adv_RegisterActivity.this, PendingScreenActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    progressBar.setVisibility(View.GONE);
                    btnSubmit.setEnabled(true);
                    Toast.makeText(this, "DB update failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
