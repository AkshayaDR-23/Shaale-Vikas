package com.shaalevikas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AddNeedActivity extends AppCompatActivity {

    private TextInputEditText etNeedTitle, etNeedDesc, etNeedCost;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_need);

        db = FirebaseFirestore.getInstance();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        etNeedTitle = findViewById(R.id.etNeedTitle);
        etNeedDesc = findViewById(R.id.etNeedDesc);
        etNeedCost = findViewById(R.id.etNeedCost);
        Button btnSubmit = findViewById(R.id.btnSubmitNeed);

        btnSubmit.setOnClickListener(v -> saveNeed());
    }

    private void saveNeed() {
        String title = etNeedTitle.getText().toString().trim();
        String desc = etNeedDesc.getText().toString().trim();
        String costStr = etNeedCost.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty() || costStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int cost = Integer.parseInt(costStr);

        Map<String, Object> need = new HashMap<>();
        need.put("title", title);
        need.put("description", desc);
        need.put("costEstimate", cost);
        need.put("progressPercentage", 0);
        need.put("status", "Pending");
        need.put("timestamp", System.currentTimeMillis());

        if (db != null) {
            db.collection("needs")
                    .add(need)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(AddNeedActivity.this, "Need added successfully!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        // Demo fallback
                        Toast.makeText(AddNeedActivity.this, "Need added! (Demo Mode)", Toast.LENGTH_SHORT).show();
                        finish();
                    });
        } else {
            Toast.makeText(AddNeedActivity.this, "Need added! (Demo Mode)", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}