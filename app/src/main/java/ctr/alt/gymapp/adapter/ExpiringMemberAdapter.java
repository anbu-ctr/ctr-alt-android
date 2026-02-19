package ctr.alt.gymapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

import ctr.alt.gymapp.R;
import ctr.alt.gymapp.model.ExpiringMember;

public class ExpiringMemberAdapter extends RecyclerView.Adapter<ExpiringMemberAdapter.ViewHolder> {

    private List<ExpiringMember> members;
    private OnMemberClickListener listener;

    public interface OnMemberClickListener {
        void onRenewClick(ExpiringMember member);
        void onItemClick(ExpiringMember member);
    }

    public ExpiringMemberAdapter(List<ExpiringMember> members, OnMemberClickListener listener) {
        this.members = members;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expiring_member, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ExpiringMember member = members.get(position);

        holder.tvMemberName.setText(member.getMemberName());
        holder.tvPlanName.setText(member.getPlanName());
        holder.tvExpiryDate.setText("Expires: " + member.getExpiryDate());

        holder.btnRenew.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRenewClick(member);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(member);
            }
        });
    }

    @Override
    public int getItemCount() {
        return Math.min(members.size(), 5); // Show max 5 items
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvMemberName, tvPlanName, tvExpiryDate;
        MaterialButton btnRenew;

        ViewHolder(View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            tvMemberName = itemView.findViewById(R.id.tvMemberName);
            tvPlanName = itemView.findViewById(R.id.tvPlanName);
            tvExpiryDate = itemView.findViewById(R.id.tvExpiryDate);
            btnRenew = itemView.findViewById(R.id.btnRenew);
        }
    }
}