package com.shaalevikas;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.UUID;

public class AddNeedActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private TextInputEditText editTextTitle, editTextDescription, editTextCost, editTextSchoolName, editTextAddress, editTextContact;
    private ImageView imageViewSelected;
    private Uri imageUri;
    private FirebaseFirestore db;
    private FirebaseStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_need);

        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        editTextTitle = findViewById(R.id.editTextTitle);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextCost = findViewById(R.id.editTextCost);
        editTextSchoolName = findViewById(R.id.editTextSchoolName);
        editTextAddress = findViewById(R.id.editTextAddress);
        editTextContact = findViewById(R.id.editTextContact);
        imageViewSelected = findViewById(R.id.imageViewSelected);
        Button buttonSelectImage = findViewById(R.id.buttonSelectImage);
        Button buttonSave = findViewById(R.id.buttonSave);

        buttonSelectImage.setOnClickListener(v -> openImagePicker());

        buttonSave.setOnClickListener(v -> saveNeed());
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
            imageUri = data.getData();
            imageViewSelected.setImageURI(imageUri);
        }
    }

    private void saveNeed() {
        String title = editTextTitle.getText().toString().trim();
        String schoolName = editTextSchoolName.getText().toString().trim();
        String address = editTextAddress.getText().toString().trim();
        String contact = editTextContact.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String costStr = editTextCost.getText().toString().trim();

        if (title.isEmpty() || schoolName.isEmpty() || address.isEmpty() || contact.isEmpty() || description.isEmpty() || costStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int cost = Integer.parseInt(costStr);

        if (imageUri != null) {
            uploadImageAndSaveNeed(title, schoolName, address, contact, description, cost);
        } else {
            saveToFirestore(title, schoolName, address, contact, description, cost, null);
        }
    }

    private void uploadImageAndSaveNeed(String title, String schoolName, String address, String contact, String description, int cost) {
        String fileName = UUID.randomUUID().toString();
        StorageReference ref = storage.getReference().child("needs/" + fileName);

        ref.putFile(imageUri)
                .addOnSuccessListener(taskSnapshot -> ref.getDownloadUrl().addOnSuccessListener(uri -> {
                    saveToFirestore(title, schoolName, address, contact, description, cost, uri.toString());
                }))
                .addOnFailureListener(e -> {
                    Toast.makeText(AddNeedActivity.this, "Failed to upload image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void saveToFirestore(String title, String schoolName, String address, String contact, String description, int cost, String imageUrl) {
        NeedItem need = new NeedItem(title, schoolName, address, contact, description, cost, 0, "Pending Support", imageUrl, null);

        db.collection("needs")
                .add(need)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(AddNeedActivity.this, "Need added successfully", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(AddNeedActivity.this, "Error adding need: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}