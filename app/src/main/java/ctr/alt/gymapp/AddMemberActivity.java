package ctr.alt.gymapp;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import android.Manifest;

import ctr.alt.gymapp.model.Plan;

public class AddMemberActivity extends AppCompatActivity {
    private ImageView backButton;
    private EditText fullName, phoneNumber, joinDate, feeAmount, expiryDate, notes;
    private RadioGroup gender;
    private RadioButton radioButton;
    private MaterialButton saveButton;
    private Spinner spinnerPlan;
    private Calendar joinCalendar = Calendar.getInstance();
    private SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    private List<Plan> planList;
    private Plan selectedPlan;

    private static final int SMS_PERMISSION_CODE = 100;
    private String tempName, tempPhone, tempAmount, tempJoinDate, tempExpiryDate;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_member);

        initializeViews();
        setupPlans();
        setupListeners();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.backButton);
        fullName = findViewById(R.id.fullName);
        phoneNumber = findViewById(R.id.etPhone);
        joinDate = findViewById(R.id.etJoinDate);
        feeAmount = findViewById(R.id.etFeeAmount);
        expiryDate = findViewById(R.id.etExpiryDate);
        notes = findViewById(R.id.etNotes);
        gender = findViewById(R.id.gender);
        radioButton = findViewById(R.id.rbMale);
        saveButton = findViewById(R.id.btnSaveMember);
        spinnerPlan = findViewById(R.id.spinner);
    }

    private void setupPlans() {
        planList = new ArrayList<>();
        planList.add(new Plan("Monthly Plan", 1));
        planList.add(new Plan("Quarterly Plan (3 Months)", 3));
        planList.add(new Plan("Half-Yearly Plan (6 Months)", 6));
        planList.add(new Plan("Yearly Plan (12 Months)", 12));

        ArrayAdapter<Plan> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                planList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPlan.setAdapter(adapter);

        spinnerPlan.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedPlan = planList.get(position);
                if (view != null) {
                    TextView textView = (TextView) view;
                    textView.setTextColor(Color.parseColor("#1F2937"));
                }
                calculateExpiryDate();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void setupListeners() {
        backButton.setOnClickListener(v -> finish());
        joinDate.setOnClickListener(v -> showDatePicker());
        saveButton.setOnClickListener(v -> saveMember());
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    joinCalendar.set(Calendar.YEAR, year);
                    joinCalendar.set(Calendar.MONTH, month);
                    joinCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    joinDate.setText(dateFormatter.format(joinCalendar.getTime()));
                    calculateExpiryDate();
                },
                joinCalendar.get(Calendar.YEAR),
                joinCalendar.get(Calendar.MONTH),
                joinCalendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void calculateExpiryDate() {
        if (selectedPlan != null && !joinDate.getText().toString().isEmpty()) {
            Calendar expiryCalendar = (Calendar) joinCalendar.clone();
            expiryCalendar.add(Calendar.MONTH, selectedPlan.getDurationMonth());
            expiryDate.setText(dateFormatter.format(expiryCalendar.getTime()));
        }
    }

    private void saveMember() {
        String name = fullName.getText().toString().trim();
        String phone = phoneNumber.getText().toString().trim();
        String etJoinDate = joinDate.getText().toString().trim();
        String etFeeAmount = feeAmount.getText().toString().trim();
        String etNotes = notes.getText().toString().trim();
        String etExpiryDate = expiryDate.getText().toString().trim();

        if (name.isEmpty()) {
            fullName.setError("Please enter full name");
            fullName.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            phoneNumber.setError("Please enter phone number");
            phoneNumber.requestFocus();
            return;
        }

        if (phone.length() != 10) {
            phoneNumber.setError("Please enter valid 10-digit phone number");
            phoneNumber.requestFocus();
            return;
        }

        if (etJoinDate.isEmpty()) {
            Toast.makeText(this, "Please select join date", Toast.LENGTH_SHORT).show();
            return;
        }

        if (etFeeAmount.isEmpty()) {
            feeAmount.setError("Please enter fee amount");
            feeAmount.requestFocus();
            return;
        }

        int selectedGenderId = gender.getCheckedRadioButtonId();
        RadioButton selectedGenderButton = findViewById(selectedGenderId);
        String gender = selectedGenderButton.getText().toString();

        showSMSConfirmationDialog(name, phone, etFeeAmount, etJoinDate, etExpiryDate);

        // TODO: Save to database
        // Member member = new Member(fullName, phone, gender, selectedPlan.getName(),
        //                           joinDate, feeAmount, etExpiryDate.getText().toString(), notes);
        // database.saveMember(member);

    }
    private void showSMSConfirmationDialog(String name, String phone, String amount, String joinDate, String expiryDate) {
        new AlertDialog.Builder(this)
                .setTitle("Send SMS Notification")
                .setMessage("Do you want to send payment confirmation SMS to " + name + "?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    // Check permission before sending
                    if (checkSMSPermission()) {
                        sendSMSDirectly(name, phone, amount, joinDate, expiryDate);
                    } else {
                        // Store data and request permission
                        tempName = name;
                        tempPhone = phone;
                        tempAmount = amount;
                        tempJoinDate = joinDate;
                        tempExpiryDate = expiryDate;
                        requestSMSPermission();
                    }
                })
                .setNegativeButton("No", (dialog, which) -> {
                    Toast.makeText(this, "Member saved without SMS", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    private boolean checkSMSPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void requestSMSPermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.SEND_SMS},
                SMS_PERMISSION_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                sendSMSDirectly(tempName, tempPhone, tempAmount, tempJoinDate, tempExpiryDate);
            } else {
                Toast.makeText(this, "SMS permission denied. Member saved without SMS.", Toast.LENGTH_LONG).show();
                finish();
            }
        }
    }

    private void sendSMSDirectly(String name, String phone, String amount, String joinDate, String expiryDate) {
        String message = "Dear " + name + ",\n\n" +
                "Thank you for joining our gym!\n" +
                "Payment Details:\n" +
                "Amount Paid: ₹" + amount + "\n" +
                "Join Date: " + joinDate + "\n" +
                "Valid Till: " + expiryDate + "\n\n" +
                "Stay Fit, Stay Healthy!\n" +
                "- Gym Management";

        try {
            SmsManager smsManager = SmsManager.getDefault();

            if (message.length() > 160) {
                ArrayList<String> parts = smsManager.divideMessage(message);
                smsManager.sendMultipartTextMessage(phone, null, parts, null, null);
            } else {
                smsManager.sendTextMessage(phone, null, message, null, null);
            }

            Toast.makeText(this, "Member saved and SMS sent successfully!", Toast.LENGTH_SHORT).show();
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Member saved but failed to send SMS: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
            finish();
        }
    }
}
