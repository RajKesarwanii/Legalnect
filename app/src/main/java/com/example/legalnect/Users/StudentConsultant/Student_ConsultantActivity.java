package com.example.legalnect.Users.StudentConsultant;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


import com.example.legalnect.R;

public class Student_ConsultantActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Student_ConsultantAdapter adapter;
    private List<Student_ConsultantModel> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_consultant);

        recyclerView = findViewById(R.id.recyclerView);

        // 🔄 Changed from HORIZONTAL to VERTICAL
        LinearLayoutManager layoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);

        contactList = new ArrayList<>();
        contactList.add(new Student_ConsultantModel("Arjun Mehra", R.drawable.student_consultant, "9876543210"));
        contactList.add(new Student_ConsultantModel("Maya Sharma", R.drawable.girl, "9123456780"));
        contactList.add(new Student_ConsultantModel("Kabir Joshi", R.drawable.boy, "9765432109"));
        contactList.add(new Student_ConsultantModel("Shalini kesarwani", R.drawable.girl, "9012345678"));
        contactList.add(new Student_ConsultantModel("Rohan Kapoor", R.drawable.boy, "9988776655"));
        contactList.add(new Student_ConsultantModel("Kajal Sahu", R.drawable.girl, "9887766554"));
        contactList.add(new Student_ConsultantModel("Pankaj Verma", R.drawable.boy, "9345678901"));
        contactList.add(new Student_ConsultantModel("Tanya Nair", R.drawable.girl, "9090909090"));
        contactList.add(new Student_ConsultantModel("Ayush Khan", R.drawable.boy, "9887766554"));

        adapter = new Student_ConsultantAdapter(this, contactList);
        recyclerView.setAdapter(adapter);

    }
}