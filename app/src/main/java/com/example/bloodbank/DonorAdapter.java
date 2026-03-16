package com.example.bloodbank;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.DonorViewHolder> {

    private List<Donor> donorList = new ArrayList<>();

    public void setDonors(List<Donor> donors) {
        this.donorList = donors;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DonorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_donor, parent, false);
        return new DonorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonorViewHolder holder, int position) {
        Donor donor = donorList.get(position);
        holder.nameTextView.setText(donor.getFullName());
        holder.locationTextView.setText(donor.getLocation());
        holder.phoneTextView.setText(donor.getPhone());
        holder.bloodBadge.setText(donor.getBloodGroup());

        holder.btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + donor.getPhone()));
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return donorList.size();
    }

    static class DonorViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, locationTextView, phoneTextView, bloodBadge;
        MaterialButton btnCall;

        public DonorViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.donorName);
            locationTextView = itemView.findViewById(R.id.donorLocation);
            phoneTextView = itemView.findViewById(R.id.donorPhone);
            bloodBadge = itemView.findViewById(R.id.bloodBadge);
            btnCall = itemView.findViewById(R.id.btnCallDonor);
        }
    }
}