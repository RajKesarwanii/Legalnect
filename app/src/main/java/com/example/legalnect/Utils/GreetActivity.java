package com.example.legalnect.Utils;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.legalnect.R;
import com.example.legalnect.Users.UserDashboardActivity;

public class GreetActivity extends AppCompatActivity {

    Button btnGetstarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Optional: hide action bar
        if (getSupportActionBar() != null) getSupportActionBar().hide();
        setContentView(R.layout.activity_greet);

        btnGetstarted = findViewById(R.id.btnGetstarted);

        btnGetstarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go to Register screen next
                Intent intent = new Intent(GreetActivity.this, UserDashboardActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
