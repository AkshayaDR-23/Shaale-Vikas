package com.shaalevikas;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Firebase is initialized in ShaaleVikasApplication

        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.logoImageView);
        TextView name = findViewById(R.id.appNameTextView);

        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(1500);
        logo.startAnimation(fadeIn);
        name.startAnimation(fadeIn);

        FirebaseAuth mAuth = FirebaseAuth.getInstance();

        // Automatically navigate to LoginActivity after 3 seconds
        new Handler().postDelayed(() -> {
            if (!isFinishing()) {
                if (mAuth.getCurrentUser() != null) {
                    startActivity(new Intent(SplashActivity.this, MainActivity.class));
                } else {
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                }
                finish();
            }
        }, 3000);

        findViewById(R.id.btnAlreadyMember).setOnClickListener(v -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        });
    }
}