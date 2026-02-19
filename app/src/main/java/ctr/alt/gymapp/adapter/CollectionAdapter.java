package ctr.alt.gymapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import ctr.alt.gymapp.R;
import ctr.alt.gymapp.model.Transaction;

public class CollectionAdapter extends RecyclerView.Adapter<CollectionAdapter.ViewHolder> {

    private List<Transaction> allTransactions;
    private List<Transaction> filteredTransactions;

    public CollectionAdapter(List<Transaction> transactions) {
        this.allTransactions = transactions;
        this.filteredTransactions = new ArrayList<>(transactions);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction transaction = filteredTransactions.get(position);

        holder.tvInitials.setText(transaction.getInitials());
        holder.tvMemberName.setText(transaction.getMemberName());
        holder.tvPlanName.setText(transaction.getPlanName());
        holder.tvDate.setText(transaction.getDate());
        holder.tvAmount.setText("₹" + String.format(Locale.getDefault(), "%,d", transaction.getAmount()));
        holder.tvPaymentMode.setText(transaction.getPaymentMode());
        holder.tvStatus.setText(transaction.getStatus());

        if (transaction.getStatus().equals("Paid")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_paid);
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
        }
    }

    @Override
    public int getItemCount() {
        return filteredTransactions.size();
    }

    public void filter(String filterType) {
        filteredTransactions.clear();

        switch (filterType) {
            case "Active":
                for (Transaction t : allTransactions) {
                    if (t.isActive()) filteredTransactions.add(t);
                }
                break;
            case "Expired":
                for (Transaction t : allTransactions) {
                    if (!t.isActive()) filteredTransactions.add(t);
                }
                break;
            case "Add-ons":
                for (Transaction t : allTransactions) {
                    if (t.getType().equals("Add-on")) filteredTransactions.add(t);
                }
                break;
            default:
                filteredTransactions.addAll(allTransactions);
                break;
        }

        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInitials, tvMemberName, tvPlanName, tvDate;
        TextView tvAmount, tvPaymentMode, tvStatus;

        ViewHolder(View itemView) {
            super(itemView);
            tvInitials = itemView.findViewById(R.id.tvInitials);
            tvMemberName = itemView.findViewById(R.id.tvMemberName);
            tvPlanName = itemView.findViewById(R.id.tvPlanName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvPaymentMode = itemView.findViewById(R.id.tvPaymentMode);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
