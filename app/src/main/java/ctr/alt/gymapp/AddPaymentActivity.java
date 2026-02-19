package ctr.alt.gymapp;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import ctr.alt.gymapp.model.Member;
import ctr.alt.gymapp.model.Payment;

public class AddPaymentActivity extends AppCompatActivity {

    private FrameLayout btnBackContainer;
    private Spinner spinnerMember;
    private EditText etAmount, etPaymentDate, etNotes;
    private RadioGroup rgPaymentMode;
    private RadioButton rbCash;
    private MaterialButton btnSavePayment;

    private Calendar paymentCalendar = Calendar.getInstance();
    private SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    private List<Member> memberList;
    private Member selectedMember;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_payment);

        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        initializeViews();
        setupMembers();
        setupListeners();

        // Set today's date as default
        etPaymentDate.setText(dateFormatter.format(paymentCalendar.getTime()));
    }

    private void initializeViews() {
        btnBackContainer = findViewById(R.id.btnBackContainer);
        spinnerMember = findViewById(R.id.spinnerMember);
        etAmount = findViewById(R.id.etAmount);
        rgPaymentMode = findViewById(R.id.rgPaymentMode);
        rbCash = findViewById(R.id.rbCash);
        etPaymentDate = findViewById(R.id.etPaymentDate);
        etNotes = findViewById(R.id.etNotes);
        btnSavePayment = findViewById(R.id.btnSavePayment);
    }

    private void setupMembers() {
        // Sample members - Replace with actual database query
        memberList = new ArrayList<>();
        memberList.add(new Member(0, "John Doe", "9876543210", "Monthly Plan", true));
        memberList.add(new Member(1, "Jane Smith", "9876543211", "Quarterly Plan", true));
        memberList.add(new Member(2, "Mike Johnson", "9876543212", "Yearly Plan", false));
        memberList.add(new Member(3, "Sarah Williams", "9876543213", "Monthly Plan", true));
        memberList.add(new Member(4, "David Brown", "9876543214", "Monthly Plan", false));
        memberList.add(new Member(5, "Emily Davis", "9876543215", "Quarterly Plan", true));
        memberList.add(new Member(6, "Robert Taylor", "9876543216", "Monthly Plan", true));
        memberList.add(new Member(7, "Lisa Anderson", "9876543217", "Yearly Plan", false));

        ArrayAdapter<Member> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                memberList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMember.setAdapter(adapter);

        spinnerMember.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedMember = memberList.get(position);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void setupListeners() {
        btnBackContainer.setOnClickListener(v -> finish());

        etPaymentDate.setOnClickListener(v -> showDatePicker());

        btnSavePayment.setOnClickListener(v -> savePayment());
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    paymentCalendar.set(Calendar.YEAR, year);
                    paymentCalendar.set(Calendar.MONTH, month);
                    paymentCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    etPaymentDate.setText(dateFormatter.format(paymentCalendar.getTime()));
                },
                paymentCalendar.get(Calendar.YEAR),
                paymentCalendar.get(Calendar.MONTH),
                paymentCalendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void savePayment() {
        // Validation
        if (selectedMember == null || selectedMember.getId() == 0) {
            Toast.makeText(this, "Please select a member", Toast.LENGTH_SHORT).show();
            return;
        }

        String amountStr = etAmount.getText().toString().trim();
        if (amountStr.isEmpty()) {
            etAmount.setError("Please enter amount");
            etAmount.requestFocus();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                etAmount.setError("Please enter valid amount");
                etAmount.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            etAmount.setError("Please enter valid amount");
            etAmount.requestFocus();
            return;
        }

        // Get selected payment mode
        int selectedPaymentModeId = rgPaymentMode.getCheckedRadioButtonId();
        RadioButton selectedPaymentModeButton = findViewById(selectedPaymentModeId);
        String paymentMode = selectedPaymentModeButton.getText().toString();

        String paymentDate = etPaymentDate.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        // Create payment object
        Payment payment = new Payment(
                selectedMember.getId(),
                selectedMember.getName(),
                amount,
                paymentMode,
                paymentDate,
                notes
        );

        // TODO: Save to database
        // database.savePayment(payment);

        // Show success message
        Toast.makeText(this,
                "Payment of ₹" + amount + " (" + paymentMode + ") saved successfully for " + selectedMember.getName(),
                Toast.LENGTH_LONG).show();

        finish();
    }
}