package com.shaalevikas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NeedAdapter extends RecyclerView.Adapter<NeedAdapter.NeedViewHolder> {

    private List<NeedItem> needs;
    private Context context;

    public NeedAdapter(List<NeedItem> needs) {
        this.needs = needs;
    }

    @NonNull
    @Override
    public NeedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_need, parent, false);
        return new NeedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NeedViewHolder holder, int position) {
        NeedItem need = needs.get(position);
        
        holder.textViewTitle.setText(need.getTitle());
        holder.textViewDescription.setText(need.getDescription());
        holder.textViewCost.setText("Estimated Cost: ₹" + need.getCostEstimate());
        holder.progressBar.setProgress(need.getProgressPercentage());
        holder.textViewProgress.setText(need.getProgressPercentage() + "% funded");
        
        // Simulate image loading
        holder.imageViewBefore.setImageResource(R.drawable.ic_baseline_photo_camera_24);
        holder.imageViewAfter.setImageResource(R.drawable.ic_baseline_photo_camera_24);
        
        // Set pledge button click listener
        holder.buttonPledge.setOnClickListener(v -> {
            Toast.makeText(context, "Pledged support for " + need.getTitle(), 
                    Toast.LENGTH_SHORT).show();
            // In real app, this would update Firebase
        });
    }

    @Override
    public int getItemCount() {
        return needs.size();
    }

    static class NeedViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle;
        TextView textViewDescription;
        TextView textViewCost;
        TextView textViewProgress;
        ProgressBar progressBar;
        Button buttonPledge;
        ImageView imageViewBefore;
        ImageView imageViewAfter;

        NeedViewHolder(View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewDescription = itemView.findViewById(R.id.textViewDescription);
            textViewCost = itemView.findViewById(R.id.textViewCost);
            textViewProgress = itemView.findViewById(R.id.textViewProgress);
            progressBar = itemView.findViewById(R.id.progressBar);
            buttonPledge = itemView.findViewById(R.id.buttonPledge);
            imageViewBefore = itemView.findViewById(R.id.imageViewBefore);
            imageViewAfter = itemView.findViewById(R.id.imageViewAfter);
        }
    }
}