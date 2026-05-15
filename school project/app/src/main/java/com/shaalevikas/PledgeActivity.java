package com.shaalevikas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class PledgeActivity extends AppCompatActivity {

    private TextInputEditText etContribution, etName;
    private CheckBox cbConfirmation;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pledge);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageView ivNeedImage = findViewById(R.id.ivNeedImage);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvCost = findViewById(R.id.tvCost);
        ProgressBar progressBar = findViewById(R.id.progressBar);
        etContribution = findViewById(R.id.etContribution);
        etName = findViewById(R.id.etName);
        cbConfirmation = findViewById(R.id.cbConfirmation);
        Button btnConfirmPledge = findViewById(R.id.btnConfirmPledge);

        String title = getIntent().getStringExtra("title");
        int cost = getIntent().getIntExtra("cost", 0);
        int progress = getIntent().getIntExtra("progress", 0);
        String imageUrl = getIntent().getStringExtra("imageUrl");

        tvTitle.setText(title);
        tvCost.setText("Target: ₹" + cost);
        progressBar.setProgress(progress);
        if (imageUrl != null && !imageUrl.isEmpty()) {
            Glide.with(this).load(imageUrl).into(ivNeedImage);
        }

        btnConfirmPledge.setOnClickListener(v -> confirmPledge(title));
    }

    private void confirmPledge(String needTitle) {
        String contribution = etContribution.getText().toString().trim();
        String name = etName.getText().toString().trim();

        if (contribution.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbConfirmation.isChecked()) {
            Toast.makeText(this, "Please confirm the pledge", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> pledge = new HashMap<>();
        pledge.put("needTitle", needTitle);
        pledge.put("donorName", name);
        pledge.put("contribution", contribution);
        pledge.put("userId", mAuth.getUid());
        pledge.put("timestamp", System.currentTimeMillis());

        db.collection("pledges")
                .add(pledge)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(PledgeActivity.this, "Thank you for your pledge!", Toast.LENGTH_LONG).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(PledgeActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}