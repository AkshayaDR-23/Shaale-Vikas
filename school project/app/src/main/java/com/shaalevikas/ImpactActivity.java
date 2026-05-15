package com.shaalevikas;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class ImpactActivity extends AppCompatActivity {

    private ImpactAdapter adapter;
    private List<ImpactItem> impactList = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_impact);

        db = FirebaseFirestore.getInstance();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Impact Gallery");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView recyclerView = findViewById(R.id.recyclerViewImpact);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ImpactAdapter(impactList);
        recyclerView.setAdapter(adapter);

        loadImpactFromFirestore();
    }

    private void loadImpactFromFirestore() {
        db.collection("impact")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        impactList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            ImpactItem item = document.toObject(ImpactItem.class);
                            impactList.add(item);
                        }
                        if (impactList.isEmpty()) {
                            impactList.addAll(createSampleImpact());
                        }
                        adapter.notifyDataSetChanged();
                    } else {
                        impactList.addAll(createSampleImpact());
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    private List<ImpactItem> createSampleImpact() {
        List<ImpactItem> samples = new ArrayList<>();
        samples.add(new ImpactItem(
            "Govt School Mysore - Roof Repair",
            "The main building roof was leaking during rains, causing disruption to classes. With the help of donors, the roof has been completely waterproofed and tiles replaced, ensuring a safe learning environment.",
            "https://images.unsplash.com/photo-1580582932707-520aed937b7b?w=500",
            "https://images.unsplash.com/photo-1590073242678-70ee3fc28e8e?w=500"
        ));
        samples.add(new ImpactItem(
            "Govt School Tumkur - New Benches",
            "Students were sitting on the floor due to a lack of furniture. Donors provided 25 new wooden benches, significantly improving the classroom experience and comfort for the children.",
            "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=500",
            "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=500"
        ));
        samples.add(new ImpactItem(
            "Govt School Chikkaballapur - Toilet Renovation",
            "Hygienic sanitation was a major concern. The renovation of the toilet blocks with modern plumbing and tiles has greatly improved student health and attendance.",
            "https://images.unsplash.com/photo-1564424223911-443695221227?w=500",
            "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500"
        ));
        return samples;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}