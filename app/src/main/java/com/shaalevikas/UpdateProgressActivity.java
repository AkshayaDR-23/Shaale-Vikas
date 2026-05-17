package com.shaalevikas;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UpdateProgressActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 2;
    private String needId;
    private TextView tvSchoolName, tvNeedTitle, tvProgressValue;
    private Spinner spinnerStatus;
    private SeekBar seekBarProgress;
    private TextInputEditText editTextUpdateMessage;
    private ImageView ivAfterPhoto;
    private Uri afterImageUri;
    private FirebaseFirestore db;
    private FirebaseStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_progress);

        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        needId = getIntent().getStringExtra("needId");
        String schoolName = getIntent().getStringExtra("schoolName");
        String title = getIntent().getStringExtra("title");
        int currentProgress = getIntent().getIntExtra("progress", 0);
        String currentStatus = getIntent().getStringExtra("status");

        tvSchoolName = findViewById(R.id.tvUpdateSchoolName);
        tvNeedTitle = findViewById(R.id.tvUpdateNeedTitle);
        tvProgressValue = findViewById(R.id.tvProgressValue);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        seekBarProgress = findViewById(R.id.seekBarProgress);
        editTextUpdateMessage = findViewById(R.id.editTextUpdateMessage);
        ivAfterPhoto = findViewById(R.id.ivAfterPhoto);
        Button btnUploadAfter = findViewById(R.id.btnUploadAfter);
        Button btnSaveUpdate = findViewById(R.id.btnSaveUpdate);

        tvSchoolName.setText(schoolName);
        tvNeedTitle.setText(title);
        tvProgressValue.setText(currentProgress + "%");
        seekBarProgress.setProgress(currentProgress);

        String[] statuses = {"Pending Support", "Support Request Received", "Support Confirmed", "Repair In Progress", "Repair Completed"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);
        
        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equals(currentStatus)) {
                spinnerStatus.setSelection(i);
                break;
            }
        }

        seekBarProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvProgressValue.setText(progress + "%");
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnUploadAfter.setOnClickListener(v -> openImagePicker());

        btnSaveUpdate.setOnClickListener(v -> saveUpdates());
    }

    private void openImagePicker() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            afterImageUri = data.getData();
            ivAfterPhoto.setImageURI(afterImageUri);
            ivAfterPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    private void saveUpdates() {
        String status = spinnerStatus.getSelectedItem().toString();
        int progress = seekBarProgress.getProgress();
        String message = editTextUpdateMessage.getText().toString().trim();

        if (needId == null || needId.isEmpty()) {
            Toast.makeText(this, "Cannot update: Need ID is missing", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> updates = new HashMap<>();
        updates.put("status", status);
        updates.put("progressPercentage", progress);
        if (!message.isEmpty()) {
            updates.put("updateMessage", message);
        }

        if (afterImageUri != null) {
            uploadAfterImageAndSave(updates);
        } else {
            updateFirestore(updates);
        }
    }

    private void uploadAfterImageAndSave(Map<String, Object> updates) {
        String fileName = UUID.randomUUID().toString();
        StorageReference ref = storage.getReference().child("impact/" + fileName);

        ref.putFile(afterImageUri)
                .addOnSuccessListener(taskSnapshot -> ref.getDownloadUrl().addOnSuccessListener(uri -> {
                    updates.put("afterImage", uri.toString());
                    updateFirestore(updates);
                }))
                .addOnFailureListener(e -> {
                    Toast.makeText(UpdateProgressActivity.this, "Failed to upload image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void updateFirestore(Map<String, Object> updates) {
        db.collection("needs").document(needId)
                .update(updates)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(UpdateProgressActivity.this, "Updates saved successfully", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(UpdateProgressActivity.this, "Error updating: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}