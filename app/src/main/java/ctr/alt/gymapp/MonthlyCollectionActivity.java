package ctr.alt.gymapp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import ctr.alt.gymapp.adapter.CollectionAdapter;
import ctr.alt.gymapp.model.Transaction;

public class MonthlyCollectionActivity extends AppCompatActivity {

    private ImageView ivBack, ivDateFilter;
    private TextView tvMonthYear, tvTotalAmount;
    private TextView tvMembershipAmount, tvPersonalTrainingAmount, tvOtherSalesAmount;
    private TextView btnAll, btnActive, btnExpired, btnAddons;
    private RecyclerView rvTransactions;
    private CollectionAdapter adapter;
    private List<Transaction> transactionList;
    private String currentFilter = "All";
    private Calendar selectedMonth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthly_collection);

        initializeViews();
        setupCurrentMonth();
        setupClickListeners();
        loadTransactions();
        setupRecyclerView();      // MUST come before setupFilterTabs()
        setupFilterTabs();        // Now adapter is initialized
        calculateSummary();
    }

    private void initializeViews() {
        ivBack = findViewById(R.id.ivBack);
        ivDateFilter = findViewById(R.id.ivDateFilter);
        tvMonthYear = findViewById(R.id.tvMonthYear);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        tvMembershipAmount = findViewById(R.id.tvMembershipAmount);
        tvPersonalTrainingAmount = findViewById(R.id.tvPersonalTrainingAmount);
        tvOtherSalesAmount = findViewById(R.id.tvOtherSalesAmount);
        btnAll = findViewById(R.id.btnAll);
        btnActive = findViewById(R.id.btnActive);
        btnExpired = findViewById(R.id.btnExpired);
        btnAddons = findViewById(R.id.btnAddons);
        rvTransactions = findViewById(R.id.rvTransactions);
    }

    private void setupCurrentMonth() {
        selectedMonth = Calendar.getInstance();
        updateMonthDisplay();
    }

    private void updateMonthDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
        tvMonthYear.setText(sdf.format(selectedMonth.getTime()));
    }

    private void setupClickListeners() {
        ivBack.setOnClickListener(v -> onBackPressed());

        ivDateFilter.setOnClickListener(v -> showMonthPicker());
    }

    private void showMonthPicker() {
        DatePickerDialog picker = new DatePickerDialog(
                this,
                (view, year, month, day) -> {
                    selectedMonth.set(Calendar.YEAR, year);
                    selectedMonth.set(Calendar.MONTH, month);
                    updateMonthDisplay();
                    loadTransactions();
                    calculateSummary();
                },
                selectedMonth.get(Calendar.YEAR),
                selectedMonth.get(Calendar.MONTH),
                1
        );
        picker.show();
    }

    private void setupFilterTabs() {
        btnAll.setOnClickListener(v -> selectTab(btnAll, "All"));
        btnActive.setOnClickListener(v -> selectTab(btnActive, "Active"));
        btnExpired.setOnClickListener(v -> selectTab(btnExpired, "Expired"));
        btnAddons.setOnClickListener(v -> selectTab(btnAddons, "Add-ons"));

        // Select default tab
        selectTab(btnAll, "All");
    }

    private void selectTab(TextView selectedTab, String filter) {
        resetTab(btnAll);
        resetTab(btnActive);
        resetTab(btnExpired);
        resetTab(btnAddons);

        selectedTab.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_selected));
        selectedTab.setTextColor(ContextCompat.getColor(this, R.color.white));

        currentFilter = filter;

        // Check if adapter is initialized before calling filter
        if (adapter != null) {
            adapter.filter(filter);
        }
    }

    private void resetTab(TextView tab) {
        tab.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_unselected));
        tab.setTextColor(ContextCompat.getColor(this, R.color.gray_text));
    }

    private void loadTransactions() {
        transactionList = new ArrayList<>();
        transactionList.add(new Transaction("John Doe", "Monthly Plan", "15 Jan 2026", 2500, "UPI", "Paid", "Membership", true));
        transactionList.add(new Transaction("Jane Smith", "Quarterly Plan", "14 Jan 2026", 6000, "Cash", "Paid", "Membership", true));
        transactionList.add(new Transaction("Mike Johnson", "Personal Training", "13 Jan 2026", 5000, "Card", "Paid", "Training", true));
        transactionList.add(new Transaction("Sarah Williams", "Yearly Plan", "12 Jan 2026", 15000, "UPI", "Pending", "Membership", true));
        transactionList.add(new Transaction("David Brown", "Supplement", "11 Jan 2026", 1500, "Cash", "Paid", "Add-on", true));
        transactionList.add(new Transaction("Emily Davis", "Monthly Plan", "10 Jan 2026", 2500, "UPI", "Paid", "Membership", false));
        transactionList.add(new Transaction("Robert Taylor", "Diet Plan", "09 Jan 2026", 3000, "Card", "Paid", "Add-on", true));
        transactionList.add(new Transaction("Lisa Anderson", "Personal Training", "08 Jan 2026", 5000, "Cash", "Paid", "Training", false));
    }

    private void setupRecyclerView() {
        adapter = new CollectionAdapter(transactionList);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvTransactions.setAdapter(adapter);
    }

    private void calculateSummary() {
        int membershipTotal = 0;
        int trainingTotal = 0;
        int otherTotal = 0;
        int grandTotal = 0;

        for (Transaction t : transactionList) {
            if (t.getStatus().equals("Paid")) {
                switch (t.getType()) {
                    case "Membership":
                        membershipTotal += t.getAmount();
                        break;
                    case "Training":
                        trainingTotal += t.getAmount();
                        break;
                    case "Add-on":
                        otherTotal += t.getAmount();
                        break;
                }
                grandTotal += t.getAmount();
            }
        }

        tvMembershipAmount.setText("₹" + formatAmount(membershipTotal));
        tvPersonalTrainingAmount.setText("₹" + formatAmount(trainingTotal));
        tvOtherSalesAmount.setText("₹" + formatAmount(otherTotal));
        tvTotalAmount.setText("₹" + formatAmount(grandTotal));
    }

    private String formatAmount(int amount) {
        return String.format(Locale.getDefault(), "%,d", amount);
    }
}