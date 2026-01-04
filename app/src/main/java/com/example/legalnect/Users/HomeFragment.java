package com.example.legalnect.Users;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.legalnect.R;
import com.example.legalnect.Users.LegalDocs.LegalDocsActivity;
import com.example.legalnect.Users.StudentConsultant.Student_ConsultantActivity;
import com.example.legalnect.Users.TopLawyers.TopLawyersActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.example.legalnect.Users.Emergency.EmergencyActivity;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;

public class HomeFragment extends Fragment {

    private TextView txtUserName;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private DocumentReference userDocRef;
    LinearLayout cardEmergency, cardTopLawyers, cdStudentConsultant, cdLegalDocs;

    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        txtUserName = view.findViewById(R.id.txtUserName);
        cardEmergency = view.findViewById(R.id.cardEmergency);
        cardTopLawyers = view.findViewById(R.id.cardTopLawyers);
        cdStudentConsultant = view.findViewById(R.id.cdStudentConsultant);
        cdLegalDocs = view.findViewById(R.id.cdLegalDocs);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        setupRealTimeUserName();

        cardEmergency.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireContext(),EmergencyActivity.class);
                startActivity(intent);
            }
        });

        cardTopLawyers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireContext(), TopLawyersActivity.class);
                startActivity(intent);
            }
        });

        cdStudentConsultant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireContext(), Student_ConsultantActivity.class);
                startActivity(intent);
            }
        });
        // Nav to leglal Docs
        cdLegalDocs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(requireContext(), LegalDocsActivity.class);
                startActivity(intent);
            }
        });

        return view;

    }


    private void setupRealTimeUserName() {
        FirebaseUser currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            String uid = currentUser.getUid();
            userDocRef = db.collection("users").document(uid);

            // Real-time listener
            userDocRef.addSnapshotListener(new EventListener<DocumentSnapshot>() {
                @Override
                public void onEvent(@Nullable DocumentSnapshot snapshot,
                                    @Nullable FirebaseFirestoreException e) {
                    if (e != null) {
                        Log.w("HomeFragment", "Listen failed.", e);
                        txtUserName.setText("User Name");
                        return;
                    }

                    if (snapshot != null && snapshot.exists()) {
                        String name = snapshot.getString("name"); // ← Use "name" here
                        txtUserName.setText(name != null ? name : "User Name");
                    } else {
                        txtUserName.setText("User Name");
                        Log.d("HomeFragment", "No such document");
                    }
                }
            });
        } else {
            txtUserName.setText("Guest");
        }
    }

}
