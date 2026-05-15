package com.shaalevikas;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProgressActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Work Progress");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerViewProgress);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<ProgressItem> progressList = new ArrayList<>();
        progressList.add(new ProgressItem("Govt School Mysore - Roof Repair", 70, "70% completed", "Roofing materials arrived & installation in progress"));
        progressList.add(new ProgressItem("Govt School Tumkur - Classroom Benches", 100, "100% completed", "All 25 benches delivered and installed"));
        progressList.add(new ProgressItem("Govt School Chikkaballapur - Toilet Renovation", 20, "20% completed", "Old plumbing fixtures removed, tiling started"));
        
        recyclerView.setAdapter(new ProgressAdapter(progressList));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}