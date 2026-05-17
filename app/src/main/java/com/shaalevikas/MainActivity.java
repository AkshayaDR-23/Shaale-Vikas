package com.shaalevikas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewNeeds;
    private RecyclerView recyclerViewDonors;
    private NeedAdapter needAdapter;
    private DonorAdapter donorAdapter;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private GridLayout adminStatsLayout;
    private FloatingActionButton fabAddNeed;
    private String userRole = "Alumni"; // Default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase
        FirebaseApp.initializeApp(this);
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize UI Elements
        recyclerViewNeeds = findViewById(R.id.recyclerViewNeeds);
        recyclerViewDonors = findViewById(R.id.recyclerViewDonors);
        adminStatsLayout = findViewById(R.id.adminStatsLayout);
        fabAddNeed = findViewById(R.id.fabAddNeed);
        
        findViewById(R.id.btnNotification).setOnClickListener(v -> 
                startActivity(new Intent(this, NotificationActivity.class)));
        
        findViewById(R.id.btnViewAllDonors).setOnClickListener(v -> 
                startActivity(new Intent(this, DonorHallOfFameActivity.class)));

        // Setup RecyclerViews
        recyclerViewNeeds.setLayoutManager(new LinearLayoutManager(this));
        needAdapter = new NeedAdapter(new ArrayList<>());
        recyclerViewNeeds.setAdapter(needAdapter);

        recyclerViewDonors.setLayoutManager(new LinearLayoutManager(this));
        donorAdapter = new DonorAdapter(new ArrayList<>());
        recyclerViewDonors.setAdapter(donorAdapter);

        setupBottomNavigation();
        checkUserRole();
        fetchNeeds();
        fetchDonors();
    }

    private void checkUserRole() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            // Demo mode or Guest
            updateUIForRole("Alumni");
            return;
        }

        db.collection("users").document(user.getUid())
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        userRole = documentSnapshot.getString("role");
                        updateUIForRole(userRole);
                    }
                })
                .addOnFailureListener(e -> updateUIForRole("Alumni"));
    }

    private void updateUIForRole(String role) {
        if ("School Admin".equals(role)) {
            adminStatsLayout.setVisibility(View.VISIBLE);
            fabAddNeed.setVisibility(View.VISIBLE);
            fabAddNeed.setOnClickListener(v -> 
                    startActivity(new Intent(this, AddNeedActivity.class)));
        } else {
            adminStatsLayout.setVisibility(View.GONE);
            fabAddNeed.setVisibility(View.GONE);
        }
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_needs) {
                startActivity(new Intent(this, ImpactActivity.class));
                return true;
            } else if (id == R.id.nav_donors) {
                startActivity(new Intent(this, DonorHallOfFameActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void fetchNeeds() {
        if (db == null) {
            needAdapter.updateData(createSampleNeeds());
            return;
        }

        db.collection("needs")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        needAdapter.updateData(createSampleNeeds());
                        return;
                    }

                    List<NeedItem> needs = new ArrayList<>();
                    if (value != null && !value.isEmpty()) {
                        for (com.google.firebase.firestore.DocumentSnapshot doc : value.getDocuments()) {
                            NeedItem item = doc.toObject(NeedItem.class);
                            if (item != null) needs.add(item);
                        }
                        needAdapter.updateData(needs);
                    } else {
                        needAdapter.updateData(createSampleNeeds());
                    }
                });
    }

    private void fetchDonors() {
        if (db == null) {
            donorAdapter.updateData(createSampleDonors());
            return;
        }

        db.collection("donors")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(5)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        donorAdapter.updateData(createSampleDonors());
                        return;
                    }

                    List<DonorItem> donors = new ArrayList<>();
                    if (value != null && !value.isEmpty()) {
                        for (com.google.firebase.firestore.DocumentSnapshot doc : value.getDocuments()) {
                            DonorItem item = doc.toObject(DonorItem.class);
                            if (item != null) donors.add(item);
                        }
                        donorAdapter.updateData(donors);
                    } else {
                        donorAdapter.updateData(createSampleDonors());
                    }
                });
    }

    private List<NeedItem> createSampleNeeds() {
        List<NeedItem> needs = new ArrayList<>();
        
        // Sample needs for rural schools
        needs.add(new NeedItem(
            "Toilet Repair",
            "Repair leaking pipes and install new fixtures in school toilets",
            15000,
            60,
            "toilet_before.jpg",
            "toilet_after.jpg"
        ));
        
        needs.add(new NeedItem(
            "Classroom Paint",
            "Paint all 5 classrooms with eco-friendly paint",
            8000,
            25,
            "classroom_before.jpg",
            "classroom_after.jpg"
        ));
        
        needs.add(new NeedItem(
            "Library Books",
            "Purchase 100 new storybooks for school library",
            5000,
            95,
            "library_before.jpg",
            "library_after.jpg"
        ));
        
        needs.add(new NeedItem(
            "Science Lab Equipment",
            "Buy basic science equipment for practical experiments",
            12000,
            10,
            "lab_before.jpg",
            "lab_after.jpg"
        ));
        
        return needs;
    }

    private List<DonorItem> createSampleDonors() {
        List<DonorItem> donors = new ArrayList<>();
        
        donors.add(new DonorItem("Rajesh Kumar", "Paints for wall", "3 days ago"));
        donors.add(new DonorItem("Priya Sharma", "Toilet repair materials", "1 week ago"));
        donors.add(new DonorItem("Amit Patel", "Library books", "2 weeks ago"));
        donors.add(new DonorItem("Neha Gupta", "Science lab equipment", "1 month ago"));
        
        return donors;
    }
}