package com.shaalevikas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.DonorViewHolder> {

    private List<DonorItem> donors;
    private Context context;

    public DonorAdapter(List<DonorItem> donors) {
        this.donors = donors;
    }

    @NonNull
    @Override
    public DonorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_donor, parent, false);
        return new DonorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonorViewHolder holder, int position) {
        DonorItem donor = donors.get(position);
        
        holder.textViewDonorName.setText(donor.getName());
        holder.textViewDonation.setText("Donated: " + donor.getDonation());
        holder.textViewDate.setText(donor.getDate());
        
        // Simulate avatar loading
        holder.imageViewAvatar.setImageResource(R.drawable.ic_baseline_person_24);
    }

    @Override
    public int getItemCount() {
        return donors.size();
    }

    static class DonorViewHolder extends RecyclerView.ViewHolder {
        TextView textViewDonorName;
        TextView textViewDonation;
        TextView textViewDate;
        ImageView imageViewAvatar;
        TextView textViewBadge;

        DonorViewHolder(View itemView) {
            super(itemView);
            textViewDonorName = itemView.findViewById(R.id.textViewDonorName);
            textViewDonation = itemView.findViewById(R.id.textViewDonation);
            textViewDate = itemView.findViewById(R.id.textViewDate);
            imageViewAvatar = itemView.findViewById(R.id.imageViewAvatar);
            textViewBadge = itemView.findViewById(R.id.textViewBadge);
        }
    }
}