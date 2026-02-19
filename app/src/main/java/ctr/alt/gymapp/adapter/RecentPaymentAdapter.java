package ctr.alt.gymapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ctr.alt.gymapp.R;
import ctr.alt.gymapp.model.RecentPayment;

public class RecentPaymentAdapter extends RecyclerView.Adapter<RecentPaymentAdapter.ViewHolder> {

    private List<RecentPayment> payments;
    private OnPaymentClickListener listener;

    public interface OnPaymentClickListener {
        void onPaymentClick(RecentPayment payment);
    }

    public RecentPaymentAdapter(List<RecentPayment> payments, OnPaymentClickListener listener) {
        this.payments = payments;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recent_payment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RecentPayment payment = payments.get(position);

        // Add null checks before setting text
        if (holder.tvMemberName != null) {
            holder.tvMemberName.setText(payment.getMemberName());
        }

        if (holder.tvPaymentDate != null) {
            holder.tvPaymentDate.setText(payment.getPaymentDate());
        }

        if (holder.tvAmountPaid != null) {
            holder.tvAmountPaid.setText("₹" + payment.getAmount());
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPaymentClick(payment);
            }
        });
    }

    @Override
    public int getItemCount() {
        return Math.min(payments.size(), 5); // Show max 5 items
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvMemberName, tvPaymentDate, tvAmountPaid;

        ViewHolder(View itemView) {
            super(itemView);

            // Find views with proper error handling
            try {
                ivAvatar = itemView.findViewById(R.id.ivAvatar);
                tvMemberName = itemView.findViewById(R.id.tvMemberName);
                tvPaymentDate = itemView.findViewById(R.id.tvPaymentDate);
                tvAmountPaid = itemView.findViewById(R.id.tvAmountPaid);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}