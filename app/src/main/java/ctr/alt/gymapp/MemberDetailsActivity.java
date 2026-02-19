package ctr.alt.gymapp;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MemberDetailsActivity extends AppCompatActivity {

    // Header Views
    private ImageView ivBack, ivProfilePhoto;
    private TextView tvMemberName, tvMemberId, tvStatus;
    private CardView cvStatusBadge;

    // Quick Info Views
    private TextView tvQuickPlan, tvQuickExpiry, tvQuickPaid, tvQuickPending;

    // Personal Details Views
    private TextView tvPhone, tvEmail, tvGender, tvAge, tvAddress;

    // Membership Details Views
    private TextView tvPlanType, tvStartDate, tvEndDate, tvTrainer;
    private SwitchMaterial switchAutoRenew;

    // Attendance Summary Views
    private TextView tvAttendanceCount, tvLastAttended, tvAttendancePercent;
    private ProgressBar progressAttendance;

    // Payment History Views
    private RecyclerView rvPaymentHistory;
    private TextView tvViewAllPayments;
    private PaymentHistoryAdapter paymentAdapter;

    // Action Buttons
    private MaterialButton btnRenewMembership, btnMarkAttendance, btnAddPayment, btnEditMember;

    // Member Data (In real app, fetch from database or API)
    private Member member;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_details);

        // Initialize views
        initializeViews();

        // Load member data (mock data for now)
        loadMemberData();

        // Setup UI with member data
        setupMemberUI();

        // Setup click listeners
        setupClickListeners();

        // Setup payment history
        setupPaymentHistory();
    }

    private void initializeViews() {
        // Header
        ivBack = findViewById(R.id.ivBack);
        ivProfilePhoto = findViewById(R.id.ivProfilePhoto);
        tvMemberName = findViewById(R.id.tvMemberName);
        tvMemberId = findViewById(R.id.tvMemberId);
        tvStatus = findViewById(R.id.tvStatus);
        cvStatusBadge = findViewById(R.id.cvStatusBadge);

        // Quick Info
        tvQuickPlan = findViewById(R.id.tvQuickPlan);
        tvQuickExpiry = findViewById(R.id.tvQuickExpiry);
        tvQuickPaid = findViewById(R.id.tvQuickPaid);
        tvQuickPending = findViewById(R.id.tvQuickPending);

        // Personal Details
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);
        tvGender = findViewById(R.id.tvGender);
        tvAge = findViewById(R.id.tvAge);
        tvAddress = findViewById(R.id.tvAddress);

        // Membership Details
        tvPlanType = findViewById(R.id.tvPlanType);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvEndDate = findViewById(R.id.tvEndDate);
        tvTrainer = findViewById(R.id.tvTrainer);
        switchAutoRenew = findViewById(R.id.switchAutoRenew);

        // Attendance Summary
        tvAttendanceCount = findViewById(R.id.tvAttendanceCount);
        tvLastAttended = findViewById(R.id.tvLastAttended);
        tvAttendancePercent = findViewById(R.id.tvAttendancePercent);
        progressAttendance = findViewById(R.id.progressAttendance);

        // Payment History
        rvPaymentHistory = findViewById(R.id.rvPaymentHistory);
        tvViewAllPayments = findViewById(R.id.tvViewAllPayments);

        // Action Buttons
        btnRenewMembership = findViewById(R.id.btnRenewMembership);
        btnMarkAttendance = findViewById(R.id.btnMarkAttendance);
        btnAddPayment = findViewById(R.id.btnAddPayment);
        btnEditMember = findViewById(R.id.btnEditMember);
    }

    private void loadMemberData() {
        // In real app, load from database or receive from Intent
        // For now, using mock data
        member = new Member(
                "GM12345",
                "Rajesh Kumar",
                "+91 98765 43210",
                "rajesh@email.com",
                "Male",
                28,
                "123, MG Road, Bangalore",
                "Gold",
                "Quarterly",
                "15 Dec 2024",
                "15 Mar 2025",
                "Amit Sharma",
                true, // Active status
                false, // Auto renew
                3000, // Total paid
                500,  // Pending amount
                18,   // Days attended this month
                "Today, 8:30 AM" // Last attended
        );
    }

    private void setupMemberUI() {
        // Profile Header
        tvMemberName.setText(member.getName());
        tvMemberId.setText("ID: " + member.getMemberId() + " • " + member.getPhone());

        // Status Badge
        if (member.isActive()) {
            tvStatus.setText("Active");
            tvStatus.setTextColor(Color.parseColor("#16A34A"));
            cvStatusBadge.setCardBackgroundColor(Color.parseColor("#DCFCE7"));
        } else {
            tvStatus.setText("Expired");
            tvStatus.setTextColor(Color.parseColor("#DC2626"));
            cvStatusBadge.setCardBackgroundColor(Color.parseColor("#FEE2E2"));
        }

        // Quick Info
        tvQuickPlan.setText(member.getPlan());
        tvQuickExpiry.setText(formatDateShort(member.getEndDate()));
        tvQuickPaid.setText("₹" + member.getTotalPaid());
        tvQuickPending.setText("₹" + member.getPendingAmount());

        // Personal Details
        tvPhone.setText(member.getPhone());
        tvEmail.setText(member.getEmail());
        tvGender.setText(member.getGender());
        tvAge.setText(member.getAge() + " years");
        tvAddress.setText(member.getAddress());

        // Membership Details
        tvPlanType.setText(member.getPlanType());
        tvStartDate.setText(member.getStartDate());
        tvEndDate.setText(member.getEndDate());
        tvTrainer.setText(member.getTrainer());
        switchAutoRenew.setChecked(member.isAutoRenew());

        // Attendance Summary
        tvAttendanceCount.setText(String.valueOf(member.getDaysAttended()));
        tvLastAttended.setText(member.getLastAttended());

        int attendanceGoal = 25; // Monthly goal
        int percentage = (member.getDaysAttended() * 100) / attendanceGoal;
        progressAttendance.setProgress(percentage);
        tvAttendancePercent.setText(member.getDaysAttended() + "/" + attendanceGoal + " days (" + percentage + "%)");
    }

    private void setupClickListeners() {
        // Back button
        ivBack.setOnClickListener(v -> finish());

        // Auto Renew Switch
        switchAutoRenew.setOnCheckedChangeListener((buttonView, isChecked) -> {
            member.setAutoRenew(isChecked);
            Toast.makeText(this, "Auto Renew " + (isChecked ? "Enabled" : "Disabled"),
                    Toast.LENGTH_SHORT).show();
            // TODO: Update in database
        });

        // View All Payments
        tvViewAllPayments.setOnClickListener(v -> {
            // TODO: Navigate to full payment history
            Toast.makeText(this, "Opening full payment history", Toast.LENGTH_SHORT).show();
        });

        // Action Buttons
        btnRenewMembership.setOnClickListener(v -> showRenewDialog());
        btnMarkAttendance.setOnClickListener(v -> markAttendance());
        btnAddPayment.setOnClickListener(v -> showAddPaymentDialog());
        btnEditMember.setOnClickListener(v -> editMember());
    }

    private void setupPaymentHistory() {
        // Mock payment data
        List<Payment> payments = new ArrayList<>();
        payments.add(new Payment("₹3,000", "15 Dec 2024", "UPI", "Paid"));
        payments.add(new Payment("₹3,000", "15 Sep 2024", "Cash", "Paid"));
        payments.add(new Payment("₹500", "15 Jun 2024", "Card", "Pending"));

        paymentAdapter = new PaymentHistoryAdapter(payments);
        rvPaymentHistory.setLayoutManager(new LinearLayoutManager(this));
        rvPaymentHistory.setAdapter(paymentAdapter);
    }

    private void showRenewDialog() {
        String[] plans = {"Monthly - ₹1,500", "Quarterly - ₹4,000", "Half Yearly - ₹7,500", "Yearly - ₹14,000"};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Renew Membership");
        builder.setItems(plans, (dialog, which) -> {
            String selectedPlan = plans[which];

            // Confirm renewal
            new AlertDialog.Builder(this)
                    .setTitle("Confirm Renewal")
                    .setMessage("Renew membership with " + selectedPlan + "?")
                    .setPositiveButton("Renew", (d, w) -> {
                        Toast.makeText(this, "Membership renewed successfully!", Toast.LENGTH_SHORT).show();
                        // TODO: Process renewal, update database, generate invoice
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        builder.show();
    }

    private void markAttendance() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Mark Attendance");
        builder.setMessage("Mark attendance for " + member.getName() + "?");
        builder.setPositiveButton("Mark", (dialog, which) -> {
            // Update attendance
            member.setDaysAttended(member.getDaysAttended() + 1);
            member.setLastAttended(getCurrentDateTime());

            // Update UI
            tvAttendanceCount.setText(String.valueOf(member.getDaysAttended()));
            tvLastAttended.setText(member.getLastAttended());

            int attendanceGoal = 25;
            int percentage = (member.getDaysAttended() * 100) / attendanceGoal;
            progressAttendance.setProgress(percentage);
            tvAttendancePercent.setText(member.getDaysAttended() + "/" + attendanceGoal + " days (" + percentage + "%)");

            Toast.makeText(this, "Attendance marked successfully!", Toast.LENGTH_SHORT).show();
            // TODO: Save to database
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showAddPaymentDialog() {
        // Create custom dialog or navigate to payment activity
        String[] paymentModes = {"Cash", "UPI", "Card", "Net Banking"};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Payment");
        builder.setMessage("Pending Amount: ₹" + member.getPendingAmount());
        builder.setItems(paymentModes, (dialog, which) -> {
            String mode = paymentModes[which];

            // In real app, show amount input dialog
            new AlertDialog.Builder(this)
                    .setTitle("Confirm Payment")
                    .setMessage("Record payment of ₹" + member.getPendingAmount() + " via " + mode + "?")
                    .setPositiveButton("Confirm", (d, w) -> {
                        // Update payment
                        member.setTotalPaid(member.getTotalPaid() + member.getPendingAmount());
                        member.setPendingAmount(0);

                        // Update UI
                        tvQuickPaid.setText("₹" + member.getTotalPaid());
                        tvQuickPending.setText("₹0");

                        Toast.makeText(this, "Payment recorded successfully!", Toast.LENGTH_SHORT).show();
                        // TODO: Save to database, generate receipt
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        builder.show();
    }

    private void editMember() {
        // TODO: Navigate to Edit Member Activity
        Toast.makeText(this, "Opening edit member screen", Toast.LENGTH_SHORT).show();
        // Intent intent = new Intent(this, EditMemberActivity.class);
        // intent.putExtra("member_id", member.getMemberId());
        // startActivity(intent);
    }

    private String formatDateShort(String fullDate) {
        // Convert "15 Dec 2024" to "15 Dec"
        try {
            String[] parts = fullDate.split(" ");
            return parts[0] + " " + parts[1];
        } catch (Exception e) {
            return fullDate;
        }
    }

    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("'Today', h:mm a", Locale.getDefault());
        return sdf.format(new Date());
    }

    // Member Model Class
    public static class Member {
        private String memberId;
        private String name;
        private String phone;
        private String email;
        private String gender;
        private int age;
        private String address;
        private String plan;
        private String planType;
        private String startDate;
        private String endDate;
        private String trainer;
        private boolean active;
        private boolean autoRenew;
        private int totalPaid;
        private int pendingAmount;
        private int daysAttended;
        private String lastAttended;

        public Member(String memberId, String name, String phone, String email, String gender,
                      int age, String address, String plan, String planType, String startDate,
                      String endDate, String trainer, boolean active, boolean autoRenew,
                      int totalPaid, int pendingAmount, int daysAttended, String lastAttended) {
            this.memberId = memberId;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.gender = gender;
            this.age = age;
            this.address = address;
            this.plan = plan;
            this.planType = planType;
            this.startDate = startDate;
            this.endDate = endDate;
            this.trainer = trainer;
            this.active = active;
            this.autoRenew = autoRenew;
            this.totalPaid = totalPaid;
            this.pendingAmount = pendingAmount;
            this.daysAttended = daysAttended;
            this.lastAttended = lastAttended;
        }

        // Getters and Setters
        public String getMemberId() { return memberId; }
        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
        public String getGender() { return gender; }
        public int getAge() { return age; }
        public String getAddress() { return address; }
        public String getPlan() { return plan; }
        public String getPlanType() { return planType; }
        public String getStartDate() { return startDate; }
        public String getEndDate() { return endDate; }
        public String getTrainer() { return trainer; }
        public boolean isActive() { return active; }
        public boolean isAutoRenew() { return autoRenew; }
        public int getTotalPaid() { return totalPaid; }
        public int getPendingAmount() { return pendingAmount; }
        public int getDaysAttended() { return daysAttended; }
        public String getLastAttended() { return lastAttended; }

        public void setAutoRenew(boolean autoRenew) { this.autoRenew = autoRenew; }
        public void setTotalPaid(int totalPaid) { this.totalPaid = totalPaid; }
        public void setPendingAmount(int pendingAmount) { this.pendingAmount = pendingAmount; }
        public void setDaysAttended(int daysAttended) { this.daysAttended = daysAttended; }
        public void setLastAttended(String lastAttended) { this.lastAttended = lastAttended; }
    }

    // Payment Model Class
    public static class Payment {
        private String amount;
        private String date;
        private String mode;
        private String status;

        public Payment(String amount, String date, String mode, String status) {
            this.amount = amount;
            this.date = date;
            this.mode = mode;
            this.status = status;
        }

        public String getAmount() { return amount; }
        public String getDate() { return date; }
        public String getMode() { return mode; }
        public String getStatus() { return status; }
    }
}
