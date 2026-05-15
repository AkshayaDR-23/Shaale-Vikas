package com.shaalevikas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;

public class NeedDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_need_details);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        ImageView ivNeedImage = findViewById(R.id.ivNeedImage);
        TextView tvSchoolName = findViewById(R.id.tvSchoolName);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvStatus = findViewById(R.id.tvStatus);
        TextView tvAddress = findViewById(R.id.tvAddress);
        TextView tvContact = findViewById(R.id.tvContact);
        TextView tvCost = findViewById(R.id.tvCost);
        TextView tvDescription = findViewById(R.id.tvDescription);
        TextView tvProgressPercent = findViewById(R.id.tvProgressPercent);
        TextView tvUpdateMessage = findViewById(R.id.tvUpdateMessage);
        ProgressBar progressBar = findViewById(R.id.progressBar);
        ImageView ivBefore = findViewById(R.id.ivBefore);
        ImageView ivAfter = findViewById(R.id.ivAfter);
        Button btnInterested = findViewById(R.id.btnInterested);

        // Get data from intent
        String id = getIntent().getStringExtra("id");
        String title = getIntent().getStringExtra("title");
        String schoolName = getIntent().getStringExtra("schoolName");
        String address = getIntent().getStringExtra("address");
        String contact = getIntent().getStringExtra("contact");
        String description = getIntent().getStringExtra("description");
        int cost = getIntent().getIntExtra("cost", 0);
        int progress = getIntent().getIntExtra("progress", 0);
        String status = getIntent().getStringExtra("status");
        String updateMessage = getIntent().getStringExtra("updateMessage");
        String beforeUrl = getIntent().getStringExtra("beforeUrl");
        String afterUrl = getIntent().getStringExtra("afterUrl");

        tvSchoolName.setText(schoolName != null ? schoolName : "School Name");
        tvTitle.setText(title != null ? title : "Repair Need");
        tvStatus.setText(status != null ? status : "Pending Support");
        tvAddress.setText(address != null ? address : "Address not available");
        tvContact.setText(contact != null ? contact : "Contact not available");
        tvCost.setText("₹" + cost);
        tvDescription.setText(description != null ? description : "No description available.");
        tvProgressPercent.setText(progress + "% Completed");
        progressBar.setProgress(progress);

        if (updateMessage != null && !updateMessage.isEmpty()) {
            tvUpdateMessage.setVisibility(View.VISIBLE);
            tvUpdateMessage.setText(updateMessage);
        } else {
            tvUpdateMessage.setVisibility(View.GONE);
        }

        if (beforeUrl != null && !beforeUrl.isEmpty()) {
            Glide.with(this).load(beforeUrl).placeholder(R.drawable.ic_baseline_school_24).into(ivNeedImage);
            Glide.with(this).load(beforeUrl).placeholder(R.drawable.ic_baseline_photo_camera_24).into(ivBefore);
        }

        if (afterUrl != null && !afterUrl.isEmpty()) {
            Glide.with(this).load(afterUrl).placeholder(R.drawable.ic_baseline_photo_camera_24).into(ivAfter);
        }

        btnInterested.setOnClickListener(v -> {
            showSupportSuccessDialog();
        });

        findViewById(R.id.btnUpdateProgress).setOnClickListener(v -> {
            Intent intent = new Intent(NeedDetailsActivity.this, UpdateProgressActivity.class);
            intent.putExtra("needId", id);
            intent.putExtra("schoolName", schoolName);
            intent.putExtra("title", title);
            intent.putExtra("progress", progress);
            intent.putExtra("status", status);
            startActivity(intent);
        });
    }

    private void showSupportSuccessDialog() {
        String schoolName = getIntent().getStringExtra("schoolName");
        String title = getIntent().getStringExtra("title");
        NotificationRepository.addSupportRequestNotification(schoolName, title);

        new AlertDialog.Builder(this)
                .setTitle("Support Request")
                .setMessage("Support request submitted successfully.\nSchool admin will contact you.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
        
        Toast.makeText(this, "Notification sent to School Admin", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}