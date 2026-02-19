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
import ctr.alt.gymapp.model.PendingPayment;

public class PendingPaymentAdapter extends RecyclerView.Adapter<PendingPaymentAdapter.ViewHolder> {

    private List<PendingPayment> payments;
    private OnPaymentClickListener listener;

    public interface OnPaymentClickListener {
        void onCollectClick(PendingPayment payment);
        void onItemClick(PendingPayment payment);
    }

    public PendingPaymentAdapter(List<PendingPayment> payments, OnPaymentClickListener listener) {
        this.payments = payments;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pending_payment, parent, false);
        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PendingPayment payment = payments.get(position);

        holder.tvMemberName.setText(payment.getMemberName());
        holder.tvPendingAmount.setText("₹" + payment.getAmount());
        holder.tvDueDate.setText("Due: " + payment.getDueDate());

        holder.btnCollect.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCollectClick(payment);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(payment);
            }
        });
    }

    @Override
    public int getItemCount() {
        return Math.min(payments.size(), 5); // Show max 5 items
    }

    public void removePayment(PendingPayment payment) {
        int position = payments.indexOf(payment);
        if (position != -1) {
            payments.remove(position);
            notifyItemRemoved(position);
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvMemberName, tvPendingAmount, tvDueDate;
        MaterialButton btnCollect;

        ViewHolder(View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            tvMemberName = itemView.findViewById(R.id.tvMemberName);
            tvPendingAmount = itemView.findViewById(R.id.tvPendingAmount);
            tvDueDate = itemView.findViewById(R.id.tvDueDate);
            btnCollect = itemView.findViewById(R.id.btnCollect);
        }
    }
}