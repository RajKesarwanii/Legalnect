package com.example.legalnect.Users.TopLawyers;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.ArrayList;
import java.util.List;

public class TopLawyersActivity extends AppCompatActivity {
    private RecyclerView rvLawyers;
    private TopLawyerAdapter adapter;
    private List<TopLawyersModel> lawyerList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top_lawyers);

        rvLawyers = findViewById(R.id.rv_lawyers);
        rvLawyers.setLayoutManager(new LinearLayoutManager(this));
        rvLawyers.setHasFixedSize(true);

        lawyerList = new ArrayList<>();
        lawyerList.add(new TopLawyersModel("Adv. Rajesh Sharma", "MG Road, Lucknow", "2000", "9876543210"));
        lawyerList.add(new TopLawyersModel("Adv. Anjali Singh", "Hazratganj, Lucknow", "2500", "9123456780"));
        lawyerList.add(new TopLawyersModel("Adv. Vikram Patel", "Gomti Nagar, Lucknow", "3000", "9012345678"));
        lawyerList.add(new TopLawyersModel("Adv. Neha Verma", "Alambagh, Lucknow", "1800", "9223344556"));
        lawyerList.add(new TopLawyersModel("Adv. Sunil Kumar", "Indira Nagar, Lucknow", "2200", "9334455667"));
        lawyerList.add(new TopLawyersModel("Adv. Pooja Roy", "Aminabad, Lucknow", "2000", "9445566778"));
        lawyerList.add(new TopLawyersModel("Adv. Saurabh Yadav", "Kakori, Lucknow", "1700", "9556677889"));
        lawyerList.add(new TopLawyersModel("Adv. Ritu Bansal", "Nawabganj, Lucknow", "2600", "9667788990"));
        lawyerList.add(new TopLawyersModel("Adv. Mohit Jain", "Alambagh, Lucknow", "2100", "9778899001"));
        lawyerList.add(new TopLawyersModel("Adv. Priya Agarwal", "Gomti Nagar, Lucknow", "2400", "9889900112"));

        adapter = new TopLawyerAdapter(this, lawyerList);
        rvLawyers.setAdapter(adapter);
    }
}