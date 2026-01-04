package com.example.legalnect.Users.Emergency;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.ArrayList;
import java.util.List;

public class EmergencyActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EmergencyAdapter adapter;
    private List<EmergencyContact> contactList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency);

        recyclerView = findViewById(R.id.recyclerView);

        // 🔄 Changed from HORIZONTAL to VERTICAL
        LinearLayoutManager layoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);

        contactList = new ArrayList<>();
        contactList.add(new EmergencyContact("Police", R.drawable.ic_police, "112"));
        contactList.add(new EmergencyContact("Ambulance", R.drawable.ic_ambulance, "102"));
        contactList.add(new EmergencyContact("National Human Rights Commission ", R.drawable.ic_human, "14433"));
        contactList.add(new EmergencyContact("National Consumer", R.drawable.ic_consumer, "1915"));
        contactList.add(new EmergencyContact("National Cybercrime Reporting", R.drawable.ic_cyber, "1930"));
        contactList.add(new EmergencyContact("Women helpline", R.drawable.ic_womensss, "181"));
        contactList.add(new EmergencyContact("Senior Citizens helpline", R.drawable.ic_senior, "14567"));




        adapter = new EmergencyAdapter(this, contactList);
        recyclerView.setAdapter(adapter);
    }

}