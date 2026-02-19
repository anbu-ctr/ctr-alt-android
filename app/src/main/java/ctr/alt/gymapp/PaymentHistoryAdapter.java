package ctr.alt.gymapp;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PaymentHistoryAdapter extends RecyclerView.Adapter<PaymentHistoryAdapter.PaymentViewHolder> {

    private List<MemberDetailsActivity.Payment> payments;

    public PaymentHistoryAdapter(List<MemberDetailsActivity.Payment> payments) {
        this.payments = payments;
    }

    @NonNull
    @Override
    public PaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_payment_history, parent, false);
        return new PaymentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaymentViewHolder holder, int position) {
        MemberDetailsActivity.Payment payment = payments.get(position);

        holder.tvPaymentAmount.setText(payment.getAmount());
        holder.tvPaymentDate.setText(payment.getDate() + " • " + payment.getMode());
        holder.tvPaymentStatus.setText(payment.getStatus());

        // Set status badge color based on status
        if (payment.getStatus().equals("Paid")) {
            holder.tvPaymentStatus.setTextColor(Color.parseColor("#16A34A"));
            holder.cvPaymentStatus.setCardBackgroundColor(Color.parseColor("#DCFCE7"));
        } else if (payment.getStatus().equals("Pending")) {
            holder.tvPaymentStatus.setTextColor(Color.parseColor("#DC2626"));
            holder.cvPaymentStatus.setCardBackgroundColor(Color.parseColor("#FEE2E2"));
        } else {
            holder.tvPaymentStatus.setTextColor(Color.parseColor("#F59E0B"));
            holder.cvPaymentStatus.setCardBackgroundColor(Color.parseColor("#FEF3C7"));
        }
    }

    @Override
    public int getItemCount() {
        return payments.size();
    }

    static class PaymentViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPaymentIcon;
        TextView tvPaymentAmount, tvPaymentDate, tvPaymentStatus;
        CardView cvPaymentStatus;

        public PaymentViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPaymentIcon = itemView.findViewById(R.id.ivPaymentIcons);
            tvPaymentAmount = itemView.findViewById(R.id.tvPaymentAmounts);
            tvPaymentDate = itemView.findViewById(R.id.tvPaymentDates);
            tvPaymentStatus = itemView.findViewById(R.id.tvPaymentsStatus);
            cvPaymentStatus = itemView.findViewById(R.id.cvPaymentsStatus);
        }
    }
}