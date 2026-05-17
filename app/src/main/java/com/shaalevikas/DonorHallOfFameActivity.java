package com.shaalevikas;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class DonorHallOfFameActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DonorAdapter adapter;
    private List<DonorItem> donorList = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_hall_of_fame);

        db = FirebaseFirestore.getInstance();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Hall of Fame");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        recyclerView = findViewById(R.id.recyclerViewAllDonors);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DonorAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        loadDonors();
        setupBottomNavigation();
    }

    private void loadDonors() {
        if (db == null) {
            db = FirebaseFirestore.getInstance();
        }
        
        db.collection("donors")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .addSnapshotListener((value, error) -> {
                    List<DonorItem> list = new ArrayList<>();
                    if (value != null && !value.isEmpty()) {
                        for (com.google.firebase.firestore.DocumentSnapshot doc : value.getDocuments()) {
                            DonorItem item = doc.toObject(DonorItem.class);
                            if (item != null) list.add(item);
                        }
                        adapter.updateData(list);
                    } else {
                        // Demo fallback
                        list.add(new DonorItem("Rajesh Kumar", "Pledged ₹ 5,000", "2 days ago"));
                        list.add(new DonorItem("Priya Sharma", "Donated 50 Books", "1 week ago"));
                        list.add(new DonorItem("Amit Patel", "Pledged ₹ 10,000", "2 weeks ago"));
                        list.add(new DonorItem("Neha Gupta", "Pledged ₹ 2,500", "1 month ago"));
                        adapter.updateData(list);
                    }
                });
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_donors);
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                return true;
            } else if (id == R.id.nav_needs) {
                startActivity(new Intent(this, ImpactActivity.class));
                return true;
            } else if (id == R.id.nav_donors) {
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}