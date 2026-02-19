package ctr.alt.gymapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import ctr.alt.gymapp.AddMemberActivity;
import ctr.alt.gymapp.MemberDetailsActivity;
import ctr.alt.gymapp.R;
import ctr.alt.gymapp.adapter.ExpiringMemberAdapter;
import ctr.alt.gymapp.adapter.PendingPaymentAdapter;
import ctr.alt.gymapp.adapter.RecentPaymentAdapter;
import ctr.alt.gymapp.model.ExpiringMember;
import ctr.alt.gymapp.model.PendingPayment;
import ctr.alt.gymapp.model.RecentPayment;

public class HomeFragment extends Fragment {

    // Header Views
    private TextView tvGreeting;
    private CardView cvNotification;

    // Summary Card Views
    private TextView tvTodayCollection, tvMonthCollection, tvActiveMembers, tvPendingCount;

    // Section Title Views
    private TextView tvViewAllPending, tvViewAllExpiring, tvViewAllPayments;

    // RecyclerViews
    private RecyclerView rvPendingPayments, rvExpiringSoon, rvRecentPayments;

    // Adapters
    private PendingPaymentAdapter pendingPaymentAdapter;
    private ExpiringMemberAdapter expiringMemberAdapter;
    private RecentPaymentAdapter recentPaymentAdapter;

    // FAB
    private FloatingActionButton fabAddMember;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        initializeViews(view);
        setupGreeting();
        loadSummaryData();
        setupRecyclerViews();
        setupClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        // Header
        tvGreeting = view.findViewById(R.id.tvGreeting);
        cvNotification = view.findViewById(R.id.cvNotification);

        // Summary Cards
        tvTodayCollection = view.findViewById(R.id.tvTodayCollection);
        tvMonthCollection = view.findViewById(R.id.tvMonthCollection);
        tvActiveMembers = view.findViewById(R.id.tvActiveMembers);
        tvPendingCount = view.findViewById(R.id.tvPendingCount);

        // View All Links
        tvViewAllPending = view.findViewById(R.id.tvViewAllPending);
        tvViewAllExpiring = view.findViewById(R.id.tvViewAllExpiring);
        tvViewAllPayments = view.findViewById(R.id.tvViewAllPayments);

        // RecyclerViews
        rvPendingPayments = view.findViewById(R.id.rvPendingPayments);
        rvExpiringSoon = view.findViewById(R.id.rvExpiringSoon);
        rvRecentPayments = view.findViewById(R.id.rvRecentPayments);

        // FAB
        fabAddMember = view.findViewById(R.id.fabAddMember);
    }

    private void setupGreeting() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning, Admin 👋";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon, Admin 👋";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening, Admin 👋";
        } else {
            greeting = "Good Night, Admin 👋";
        }

        tvGreeting.setText(greeting);
    }

    private void loadSummaryData() {
        // TODO: Load from database
        tvTodayCollection.setText("₹12,500");
        tvMonthCollection.setText("₹3,45,000");
        tvActiveMembers.setText("156");
        tvPendingCount.setText("12");
    }

    private void setupRecyclerViews() {
        // Setup Pending Payments RecyclerView
        List<PendingPayment> pendingPayments = loadPendingPayments();
        pendingPaymentAdapter = new PendingPaymentAdapter(pendingPayments, new PendingPaymentAdapter.OnPaymentClickListener() {
            @Override
            public void onCollectClick(PendingPayment payment) {
                showCollectPaymentDialog(payment);
            }

            @Override
            public void onItemClick(PendingPayment payment) {
                openMemberDetails(payment.getMemberId());
            }
        });
        rvPendingPayments.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPendingPayments.setAdapter(pendingPaymentAdapter);

        // Setup Expiring Soon RecyclerView
        List<ExpiringMember> expiringMembers = loadExpiringMembers();
        expiringMemberAdapter = new ExpiringMemberAdapter(expiringMembers, new ExpiringMemberAdapter.OnMemberClickListener() {
            @Override
            public void onRenewClick(ExpiringMember member) {
                showRenewDialog(member);
            }

            @Override
            public void onItemClick(ExpiringMember member) {
                openMemberDetails(member.getMemberId());
            }
        });
        rvExpiringSoon.setLayoutManager(new LinearLayoutManager(getContext()));
        rvExpiringSoon.setAdapter(expiringMemberAdapter);

        // Setup Recent Payments RecyclerView
        List<RecentPayment> recentPayments = loadRecentPayments();
        recentPaymentAdapter = new RecentPaymentAdapter(recentPayments, payment -> {
            openMemberDetails(payment.getMemberId());
        });
        rvRecentPayments.setLayoutManager(new LinearLayoutManager(getContext()));
        rvRecentPayments.setAdapter(recentPaymentAdapter);
    }

    private void setupClickListeners() {
        cvNotification.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Notifications", Toast.LENGTH_SHORT).show();
        });

        tvViewAllPending.setOnClickListener(v -> {
            Toast.makeText(getContext(), "View All Pending Payments", Toast.LENGTH_SHORT).show();
        });

        tvViewAllExpiring.setOnClickListener(v -> {
            Toast.makeText(getContext(), "View All Expiring Members", Toast.LENGTH_SHORT).show();
        });

        tvViewAllPayments.setOnClickListener(v -> {
            Toast.makeText(getContext(), "View All Payments", Toast.LENGTH_SHORT).show();
        });

        fabAddMember.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddMemberActivity.class);
            startActivity(intent);
        });
    }

    private List<PendingPayment> loadPendingPayments() {
        List<PendingPayment> payments = new ArrayList<>();
        payments.add(new PendingPayment("1", "Rajesh Kumar", 3000, "15 Feb"));
        payments.add(new PendingPayment("2", "Priya Sharma", 2500, "16 Feb"));
        payments.add(new PendingPayment("3", "Amit Patel", 3000, "17 Feb"));
        payments.add(new PendingPayment("4", "Sneha Singh", 1500, "18 Feb"));
        payments.add(new PendingPayment("5", "Vikram Mehta", 2000, "19 Feb"));
        return payments;
    }

    private List<ExpiringMember> loadExpiringMembers() {
        List<ExpiringMember> members = new ArrayList<>();
        members.add(new ExpiringMember("1", "Ananya Reddy", "Gold Plan", "18 Feb"));
        members.add(new ExpiringMember("2", "Rohan Verma", "Silver Plan", "19 Feb"));
        members.add(new ExpiringMember("3", "Kavya Nair", "Platinum Plan", "20 Feb"));
        members.add(new ExpiringMember("4", "Arjun Singh", "Gold Plan", "21 Feb"));
        return members;
    }

    private List<RecentPayment> loadRecentPayments() {
        List<RecentPayment> payments = new ArrayList<>();
        payments.add(new RecentPayment("1", "Amit Patel", 3000, "15 Feb, 2:30 PM"));
        payments.add(new RecentPayment("2", "Neha Gupta", 2500, "15 Feb, 11:45 AM"));
        payments.add(new RecentPayment("3", "Ravi Kumar", 3500, "14 Feb, 5:15 PM"));
        payments.add(new RecentPayment("4", "Priya Shah", 1500, "14 Feb, 3:20 PM"));
        payments.add(new RecentPayment("5", "Sanjay Reddy", 4000, "13 Feb, 6:00 PM"));
        return payments;
    }

    private void showCollectPaymentDialog(PendingPayment payment) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(requireContext());
        builder.setTitle("Collect Payment");
        builder.setMessage("Collect ₹" + payment.getAmount() + " from " + payment.getMemberName() + "?");
        builder.setPositiveButton("Collect", (dialog, which) -> {
            Toast.makeText(getContext(), "Payment collected from " + payment.getMemberName(), Toast.LENGTH_SHORT).show();
            pendingPaymentAdapter.removePayment(payment);
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showRenewDialog(ExpiringMember member) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(requireContext());
        builder.setTitle("Renew Membership");
        builder.setMessage("Renew membership for " + member.getMemberName() + "?");
        builder.setPositiveButton("Renew", (dialog, which) -> {
            Toast.makeText(getContext(), "Renewing membership for " + member.getMemberName(), Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void openMemberDetails(String memberId) {
        Intent intent = new Intent(getContext(), MemberDetailsActivity.class);
        intent.putExtra("member_id", memberId);
        startActivity(intent);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadSummaryData();
    }
}