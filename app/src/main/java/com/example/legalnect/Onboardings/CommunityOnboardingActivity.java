package com.example.legalnect.Onboardings;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.legalnect.Users.UserDashboardActivity;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.legalnect.R;
import com.example.legalnect.Utils.GreetActivity;

public class CommunityOnboardingActivity extends AppCompatActivity {

    Button btnNext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_community_onboarding);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnNext = findViewById(R.id.btnNext);

        //intent next onboard
        btnNext.setOnClickListener(v ->  {
            startActivity(new Intent(CommunityOnboardingActivity.this, GreetActivity.class));
        });
    }
}