 package com.example.legalnect.Users.LegalDocs;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.ArrayList;
import java.util.List;

 public class LegalDocsActivity extends AppCompatActivity {


    RecyclerView recyclerView;
    DocumentAdapter adapter;
    List<DocumentModel> docList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_legal_docs);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        docList = new ArrayList<>();

        // ✅ Added charge values
        docList.add(new DocumentModel("Income Certificate", R.drawable.ic_income, "₹70"));
        docList.add(new DocumentModel("Caste Certificate", R.drawable.ic_caste, "₹70"));
        docList.add(new DocumentModel("Domicile Certificate", R.drawable.ic_domicile, "₹70"));
        docList.add(new DocumentModel("Pan Card", R.drawable.ic_pan, "₹200"));
        docList.add(new DocumentModel("Voter ID Card", R.drawable.ic_voter, "₹100"));
        docList.add(new DocumentModel("Death Certificate", R.drawable.ic_death, "₹200"));

        adapter = new DocumentAdapter(this, docList);
        recyclerView.setAdapter(adapter);

    }
}