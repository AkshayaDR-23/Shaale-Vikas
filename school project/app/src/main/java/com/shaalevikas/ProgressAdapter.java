package com.shaalevikas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProgressAdapter extends RecyclerView.Adapter<ProgressAdapter.ProgressViewHolder> {

    private List<ProgressItem> progressList;

    public ProgressAdapter(List<ProgressItem> progressList) {
        this.progressList = progressList;
    }

    @NonNull
    @Override
    public ProgressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_progress, parent, false);
        return new ProgressViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProgressViewHolder holder, int position) {
        ProgressItem item = progressList.get(position);
        holder.textViewProjectName.setText(item.getProjectName());
        holder.progressBarWork.setProgress(item.getProgress());
        holder.textViewStatus.setText("Status: " + item.getStatus());
        holder.textViewUpdate.setText("Last update: " + item.getLastUpdate());
    }

    @Override
    public int getItemCount() {
        return progressList.size();
    }

    static class ProgressViewHolder extends RecyclerView.ViewHolder {
        TextView textViewProjectName, textViewStatus, textViewUpdate;
        ProgressBar progressBarWork;

        public ProgressViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewProjectName = itemView.findViewById(R.id.textViewProjectName);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
            textViewUpdate = itemView.findViewById(R.id.textViewUpdate);
            progressBarWork = itemView.findViewById(R.id.progressBarWork);
        }
    }
}