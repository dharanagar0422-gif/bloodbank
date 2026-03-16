package com.example.bloodbank;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    private List<BloodRequest> requestList = new ArrayList<>();

    public void setRequests(List<BloodRequest> requests) {
        this.requestList = requests;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_request, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        BloodRequest request = requestList.get(position);
        holder.reqName.setText(request.getRequesterName());
        holder.reqContact.setText("Contact: " + request.getContactInfo());
        holder.reqUnits.setText("Units Needed: " + request.getUnitsNeeded());
        holder.bloodBadge.setText(request.getBloodGroup());
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView reqName, reqContact, reqUnits, bloodBadge;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            reqName = itemView.findViewById(R.id.displayReqName);
            reqContact = itemView.findViewById(R.id.displayReqContact);
            reqUnits = itemView.findViewById(R.id.displayReqUnits);
            bloodBadge = itemView.findViewById(R.id.reqBloodBadge);
        }
    }
}