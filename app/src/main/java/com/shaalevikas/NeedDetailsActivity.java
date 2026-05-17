package com.shaalevikas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class NeedDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_need_details);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDesc = findViewById(R.id.tvDetailDescription);
        TextView tvCost = findViewById(R.id.tvDetailCost);
        TextView tvProgressPercent = findViewById(R.id.tvDetailProgressPercent);
        LinearProgressIndicator progressIndicator = findViewById(R.id.detailProgressBar);
        Button btnPledge = findViewById(R.id.btnPledgeBottom);
        ImageView btnBack = findViewById(R.id.btnBack);

        // Get Data from Intent
        String title = getIntent().getStringExtra("need_title");
        String desc = getIntent().getStringExtra("need_desc");
        int cost = getIntent().getIntExtra("need_cost", 0);
        int progress = getIntent().getIntExtra("need_progress", 0);

        if (title != null) {
            tvTitle.setText(title);
            tvDesc.setText(desc);
            tvCost.setText("₹ " + String.format("%,d", cost));
            tvProgressPercent.setText(progress + "%");
            progressIndicator.setProgress(progress);
        }

        btnBack.setOnClickListener(v -> finish());

        btnPledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, PledgeActivity.class);
            intent.putExtra("need_title", title);
            startActivity(intent);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}