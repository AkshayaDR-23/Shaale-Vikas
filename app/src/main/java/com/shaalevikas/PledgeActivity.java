package com.shaalevikas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class PledgeActivity extends AppCompatActivity {

    private TextInputEditText etPledgeAmount, etPledgeName;
    private CheckBox cbConfirm;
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
            getSupportActionBar().setTitle("");
        }

        TextView tvTitle = findViewById(R.id.tvPledgeNeedTitle);
        etPledgeAmount = findViewById(R.id.etPledgeAmount);
        etPledgeName = findViewById(R.id.etPledgeName);
        cbConfirm = findViewById(R.id.cbConfirm);
        Button btnConfirmPledge = findViewById(R.id.btnConfirmPledge);
        Button btnCancel = findViewById(R.id.btnCancelPledge);

        String title = getIntent().getStringExtra("need_title");
        if (title != null) {
            tvTitle.setText(title);
        }

        btnCancel.setOnClickListener(v -> finish());

        btnConfirmPledge.setOnClickListener(v -> confirmPledge(title));
    }

    private void confirmPledge(String needTitle) {
        String contribution = etPledgeAmount.getText().toString().trim();
        String name = etPledgeName.getText().toString().trim();

        if (contribution.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbConfirm.isChecked()) {
            Toast.makeText(this, "Please confirm the pledge", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> pledge = new HashMap<>();
        pledge.put("needTitle", needTitle);
        pledge.put("donorName", name);
        pledge.put("contribution", contribution);
        pledge.put("userId", mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : "guest");
        pledge.put("timestamp", System.currentTimeMillis());

        if (db != null) {
            db.collection("pledges")
                    .add(pledge)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(PledgeActivity.this, "Thank you for your pledge! 🙏", Toast.LENGTH_LONG).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        // Fallback for Demo
                        Toast.makeText(PledgeActivity.this, "Thank you for your pledge! (Demo Mode) 🙏", Toast.LENGTH_LONG).show();
                        finish();
                    });
        } else {
            Toast.makeText(PledgeActivity.this, "Thank you for your pledge! 🙏", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}