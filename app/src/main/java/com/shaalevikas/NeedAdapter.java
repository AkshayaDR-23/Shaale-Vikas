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

    public void updateData(List<NeedItem> newNeeds) {
        this.needs = newNeeds;
        notifyDataSetChanged();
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
        holder.textViewCost.setText("Estimated Cost: ₹" + need.getCostEstimate());
        holder.progressBar.setProgress(need.getProgressPercentage());
        holder.textViewProgress.setText(need.getProgressPercentage() + "% funded");
        
        // Simulate image loading
        holder.imageViewNeed.setImageResource(R.drawable.ic_baseline_school_24);
        
        // Set pledge button click listener
        holder.buttonPledge.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(context, PledgeActivity.class);
            intent.putExtra("need_title", need.getTitle());
            context.startActivity(intent);
        });

        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(context, NeedDetailsActivity.class);
            intent.putExtra("need_title", need.getTitle());
            intent.putExtra("need_desc", need.getDescription());
            intent.putExtra("need_cost", need.getCostEstimate());
            intent.putExtra("need_progress", need.getProgressPercentage());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return needs.size();
    }

    static class NeedViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle;
        TextView textViewCost;
        TextView textViewProgress;
        ProgressBar progressBar;
        Button buttonPledge;
        ImageView imageViewNeed;

        NeedViewHolder(View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewCost = itemView.findViewById(R.id.textViewCost);
            textViewProgress = itemView.findViewById(R.id.textViewProgressPercent);
            progressBar = itemView.findViewById(R.id.progressBar);
            buttonPledge = itemView.findViewById(R.id.buttonPledge);
            imageViewNeed = itemView.findViewById(R.id.imageViewNeed);
        }
    }
}