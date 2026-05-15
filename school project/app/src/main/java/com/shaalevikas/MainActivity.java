package com.shaalevikas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.firebase.FirebaseApp;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewNeeds;
    private RecyclerView recyclerViewDonors;
    private NeedAdapter needAdapter;
    private DonorAdapter donorAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase
        FirebaseApp.initializeApp(this);

        // Initialize RecyclerViews
        recyclerViewNeeds = findViewById(R.id.recyclerViewNeeds);
        recyclerViewDonors = findViewById(R.id.recyclerViewDonors);

        // Setup Needs RecyclerView
        recyclerViewNeeds.setLayoutManager(new LinearLayoutManager(this));
        needAdapter = new NeedAdapter(createSampleNeeds());
        recyclerViewNeeds.setAdapter(needAdapter);

        // Setup Donors RecyclerView
        recyclerViewDonors.setLayoutManager(new LinearLayoutManager(this));
        donorAdapter = new DonorAdapter(createSampleDonors());
        recyclerViewDonors.setAdapter(donorAdapter);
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