package com.shaalevikas;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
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
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        recyclerView = findViewById(R.id.recyclerViewAllDonors);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DonorAdapter(donorList);
        recyclerView.setAdapter(adapter);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    loadDonors("all");
                } else {
                    loadDonors("top");
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        loadDonors("all");
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_donors);
            bottomNavigation.setOnNavigationItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(DonorHallOfFameActivity.this, MainActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_needs) {
                    startActivity(new Intent(DonorHallOfFameActivity.this, MainActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_donors) {
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(DonorHallOfFameActivity.this, ProfileActivity.class));
                    finish();
                    return true;
                }
                return false;
            });
        }
    }

    private void loadDonors(String type) {
        Query query = db.collection("pledges");
        
        // In a real app, "top" might sort by amount
        if (type.equals("top")) {
            query = query.orderBy("timestamp", Query.Direction.DESCENDING).limit(10);
        } else {
            query = query.orderBy("timestamp", Query.Direction.DESCENDING);
        }

        query.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                donorList.clear();
                for (QueryDocumentSnapshot document : task.getResult()) {
                    String name = document.getString("donorName");
                    String contribution = document.getString("contribution");
                    long timestamp = document.getLong("timestamp");
                    // Simple formatting for date
                    String dateStr = "Recently";
                    donorList.add(new DonorItem(name, contribution, dateStr));
                }
                if (donorList.isEmpty()) {
                    donorList.add(new DonorItem("Rajesh Kumar", "₹15,000", "3 days ago"));
                    donorList.add(new DonorItem("Priya Sharma", "Paint materials", "1 week ago"));
                }
                adapter.notifyDataSetChanged();
            } else {
                // Fallback to samples
                donorList.clear();
                donorList.add(new DonorItem("Rajesh Kumar", "₹15,000", "3 days ago"));
                adapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
