package com.shaalevikas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ImpactAdapter extends RecyclerView.Adapter<ImpactAdapter.ImpactViewHolder> {

    private List<ImpactItem> impactList;

    public ImpactAdapter(List<ImpactItem> impactList) {
        this.impactList = impactList;
    }

    public void updateData(List<ImpactItem> newList) {
        this.impactList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ImpactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_impact, parent, false);
        return new ImpactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ImpactViewHolder holder, int position) {
        ImpactItem item = impactList.get(position);
        holder.textViewTitle.setText(item.getTitle());
        holder.textViewDescription.setText(item.getDescription());

        if (item.getBeforeImageUrl() != null && !item.getBeforeImageUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(item.getBeforeImageUrl())
                    .placeholder(R.drawable.ic_baseline_photo_camera_24)
                    .into(holder.imageViewBefore);
        } else {
            holder.imageViewBefore.setImageResource(R.drawable.ic_baseline_photo_camera_24);
        }

        if (item.getAfterImageUrl() != null && !item.getAfterImageUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(item.getAfterImageUrl())
                    .placeholder(R.drawable.ic_baseline_photo_camera_24)
                    .into(holder.imageViewAfter);
        } else {
            holder.imageViewAfter.setImageResource(R.drawable.ic_baseline_photo_camera_24);
        }
    }

    @Override
    public int getItemCount() {
        return impactList.size();
    }

    static class ImpactViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle, textViewDescription;
        ImageView imageViewBefore, imageViewAfter;

        public ImpactViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewImpactTitle);
            textViewDescription = itemView.findViewById(R.id.textViewImpactDescription);
            imageViewBefore = itemView.findViewById(R.id.imageViewBefore);
            imageViewAfter = itemView.findViewById(R.id.imageViewAfter);
        }
    }
}