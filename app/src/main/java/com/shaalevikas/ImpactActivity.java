package com.shaalevikas;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ImpactActivity extends AppCompatActivity {

    private ImpactAdapter adapter;
    private List<ImpactItem> impactList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_impact);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerViewImpact);
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 2));
        
        adapter = new ImpactAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        fetchImpactData();
    }

    private void fetchImpactData() {
        com.google.firebase.firestore.FirebaseFirestore db = com.google.firebase.firestore.FirebaseFirestore.getInstance();
        db.collection("needs")
                .whereEqualTo("status", "Completed")
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        adapter.updateData(createSampleImpact());
                        return;
                    }

                    List<ImpactItem> list = new ArrayList<>();
                    if (value != null && !value.isEmpty()) {
                        for (com.google.firebase.firestore.DocumentSnapshot doc : value.getDocuments()) {
                            ImpactItem item = doc.toObject(ImpactItem.class);
                            if (item != null) list.add(item);
                        }
                        adapter.updateData(list);
                    } else {
                        adapter.updateData(createSampleImpact());
                    }
                });
    }

    private List<ImpactItem> createSampleImpact() {
        List<ImpactItem> items = new ArrayList<>();
        items.add(new ImpactItem("Toilet Repair", "Repaired leaking pipes", "https://example.com/b1.jpg", "https://example.com/a1.jpg"));
        items.add(new ImpactItem("Classroom Paint", "Freshly painted walls", "https://example.com/b2.jpg", "https://example.com/a2.jpg"));
        return items;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}