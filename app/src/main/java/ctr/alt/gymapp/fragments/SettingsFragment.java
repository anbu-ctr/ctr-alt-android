package ctr.alt.gymapp.fragments;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;

import ctr.alt.gymapp.R;

/**
 * SettingsFragment - Shows settings screen
 *
 * This fragment will contain your SettingsActivity content
 * Just move all the code from SettingsActivity to here
 */
public class SettingsFragment extends Fragment {

    private ImageView ivGymLogo, ivEditProfile;
    private TextView tvGymName, tvOwnerName, tvPhoneNumber;

    private LinearLayout llMembershipPlans, llPaymentMethods, llInvoiceSettings;

    private SwitchMaterial switchExpiryReminder, switchPaymentReminder, switchAttendanceAlert;

    private LinearLayout llAddStaff, llManageRoles;

    // Data & Backup
    private SwitchMaterial switchCloudBackup;
    private LinearLayout llExportData, llRestoreBackup;

    // App Preferences
    private LinearLayout llLightDark, llLanguage, llDateFormat;

    // Support & Legal
    private LinearLayout llHelp, llContactSupport, llPrivacyPolicy, llTermsConditions;

    // About
    private LinearLayout llAbout;

    // Logout
    private MaterialButton btnLogout;

    // Bottom Navigation
    private BottomNavigationView bottomNavigation;

    // SharedPreferences for storing settings
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "GymSettings";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        initializeViews(view);

        loadSettings();

        setupClickListeners();

        setupSwitchListeners();

        return view;
    }

    private void initializeViews(View view) {
        ivGymLogo = view.findViewById(R.id.ivGymLogo);
        ivEditProfile = view.findViewById(R.id.ivEditProfile);
        tvGymName = view.findViewById(R.id.tvGymName);
        tvOwnerName = view.findViewById(R.id.tvOwnerName);
        tvPhoneNumber = view.findViewById(R.id.tvPhoneNumber);

        llMembershipPlans = view.findViewById(R.id.llMembershipPlans);
        llPaymentMethods = view.findViewById(R.id.llPaymentMethods);
        llInvoiceSettings = view.findViewById(R.id.llInvoiceSettings);

        switchExpiryReminder = view.findViewById(R.id.switchExpiryReminder);
        switchPaymentReminder = view.findViewById(R.id.switchPaymentReminder);
        switchAttendanceAlert = view.findViewById(R.id.switchAttendanceAlert);

        llAddStaff = view.findViewById(R.id.llAddStaff);
        llManageRoles = view.findViewById(R.id.llManageRoles);

        switchCloudBackup = view.findViewById(R.id.switchCloudBackup);
        llExportData = view.findViewById(R.id.llExportData);
        llRestoreBackup = view.findViewById(R.id.llRestoreBackup);

        llLightDark = view.findViewById(R.id.llLightDark);
        llLanguage = view.findViewById(R.id.llLanguage);
        llDateFormat = view.findViewById(R.id.llDateFormat);

        llHelp = view.findViewById(R.id.llHelp);
        llContactSupport = view.findViewById(R.id.llContactSupport);
        llPrivacyPolicy = view.findViewById(R.id.llPrivacyPolicy);
        llTermsConditions = view.findViewById(R.id.llTermsConditions);

        llAbout = view.findViewById(R.id.llAbout);

        btnLogout = view.findViewById(R.id.btnLogout);

        bottomNavigation = view.findViewById(R.id.bottomNavigation);
    }

    private void setupClickListeners() {
        // Edit Profile
        ivEditProfile.setOnClickListener(v -> {
            // TODO: Navigate to Edit Profile Activity
            Toast.makeText(getContext(), "Edit Profile", Toast.LENGTH_SHORT).show();
        });

        // Gym Settings
        llMembershipPlans.setOnClickListener(v -> {
            // TODO: Navigate to Membership Plans Activity
            Toast.makeText(getContext(), "Membership Plans", Toast.LENGTH_SHORT).show();
        });

        llPaymentMethods.setOnClickListener(v -> {
            // TODO: Navigate to Payment Methods Activity
            Toast.makeText(getContext(), "Payment Methods", Toast.LENGTH_SHORT).show();
        });

        llInvoiceSettings.setOnClickListener(v -> {
            // TODO: Navigate to Invoice Settings Activity
            Toast.makeText(getContext(), "Invoice Settings", Toast.LENGTH_SHORT).show();
        });

        // Staff & Roles
        llAddStaff.setOnClickListener(v -> {
            // TODO: Navigate to Add Staff Activity
            Toast.makeText(getContext(), "Add Staff", Toast.LENGTH_SHORT).show();
        });

        llManageRoles.setOnClickListener(v -> {
            // TODO: Navigate to Manage Roles Activity
            Toast.makeText(getContext(), "Manage Roles", Toast.LENGTH_SHORT).show();
        });

        // Data & Backup
        llExportData.setOnClickListener(v -> {
            showExportDataDialog();
        });

        llRestoreBackup.setOnClickListener(v -> {
            showRestoreBackupDialog();
        });

        // App Preferences
        llLightDark.setOnClickListener(v -> {
            showThemeDialog();
        });

        llLanguage.setOnClickListener(v -> {
            showLanguageDialog();
        });

        llDateFormat.setOnClickListener(v -> {
            showDateFormatDialog();
        });

        // Support & Legal
        llHelp.setOnClickListener(v -> {
            // TODO: Navigate to Help & FAQ Activity
            Toast.makeText(getContext(), "Help & FAQ", Toast.LENGTH_SHORT).show();
        });

        llContactSupport.setOnClickListener(v -> {
            // TODO: Navigate to Contact Support Activity
            Toast.makeText(getContext(), "Contact Support", Toast.LENGTH_SHORT).show();
        });

        llPrivacyPolicy.setOnClickListener(v -> {
            // TODO: Navigate to Privacy Policy Activity
            Toast.makeText(getContext(), "Privacy Policy", Toast.LENGTH_SHORT).show();
        });

        llTermsConditions.setOnClickListener(v -> {
            // TODO: Navigate to Terms & Conditions Activity
            Toast.makeText(getContext(), "Terms & Conditions", Toast.LENGTH_SHORT).show();
        });

        llAbout.setOnClickListener(v -> {
            showAboutDialog();
        });

        btnLogout.setOnClickListener(v -> {
            showLogoutDialog();
        });
    }

    private void setupSwitchListeners() {
        switchExpiryReminder.setOnCheckedChangeListener((buttonView, isChecked) -> {
            saveSettings("expiry_reminder", isChecked);
            Toast.makeText(getContext(), "Expiry Reminder " + (isChecked ? "Enabled" : "Disabled"),
                    Toast.LENGTH_SHORT).show();
        });

        // Payment Reminder
        switchPaymentReminder.setOnCheckedChangeListener((buttonView, isChecked) -> {
            saveSettings("payment_reminder", isChecked);
            Toast.makeText(getContext(), "Payment Reminder " + (isChecked ? "Enabled" : "Disabled"),
                    Toast.LENGTH_SHORT).show();
        });

        // Attendance Alert
        switchAttendanceAlert.setOnCheckedChangeListener((buttonView, isChecked) -> {
            saveSettings("attendance_alert", isChecked);
            Toast.makeText(getContext(), "Attendance Alert " + (isChecked ? "Enabled" : "Disabled"),
                    Toast.LENGTH_SHORT).show();
        });

        // Cloud Backup
        switchCloudBackup.setOnCheckedChangeListener((buttonView, isChecked) -> {
            saveSettings("cloud_backup", isChecked);
            if (isChecked) {
                Toast.makeText(getContext(), "Cloud Backup Enabled", Toast.LENGTH_SHORT).show();
                // TODO: Initialize cloud backup
            } else {
                Toast.makeText(getContext(), "Cloud Backup Disabled", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSettings() {
        // Load notification settings
        switchExpiryReminder.setChecked(sharedPreferences.getBoolean("expiry_reminder", true));
        switchPaymentReminder.setChecked(sharedPreferences.getBoolean("payment_reminder", true));
        switchAttendanceAlert.setChecked(sharedPreferences.getBoolean("attendance_alert", false));

        // Load cloud backup setting
        switchCloudBackup.setChecked(sharedPreferences.getBoolean("cloud_backup", true));
    }

    private void saveSettings(String key, boolean value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        editor.apply();
    }

    private void showThemeDialog() {
        String[] themes = {"Light", "Dark", "System Default"};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Select Theme");
        builder.setItems(themes, (dialog, which) -> {
            String selectedTheme = themes[which];
            Toast.makeText(getContext(), "Theme: " + selectedTheme, Toast.LENGTH_SHORT).show();
            // TODO: Implement theme change
        });
        builder.show();
    }

    private void showLanguageDialog() {
        String[] languages = {"English", "Hindi", "Tamil", "Telugu", "Kannada", "Malayalam"};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Select Language");
        builder.setItems(languages, (dialog, which) -> {
            String selectedLanguage = languages[which];
            Toast.makeText(getContext(), "Language: " + selectedLanguage, Toast.LENGTH_SHORT).show();
            // TODO: Implement language change
        });
        builder.show();
    }

    private void showDateFormatDialog() {
        String[] dateFormats = {"DD/MM/YYYY", "MM/DD/YYYY", "YYYY-MM-DD"};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Select Date Format");
        builder.setItems(dateFormats, (dialog, which) -> {
            String selectedFormat = dateFormats[which];
            Toast.makeText(getContext(), "Date Format: " + selectedFormat, Toast.LENGTH_SHORT).show();
            // TODO: Save date format preference
        });
        builder.show();
    }

    private void showExportDataDialog() {
        String[] exportOptions = {"Export as CSV", "Export as PDF", "Export as Excel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Export Data");
        builder.setItems(exportOptions, (dialog, which) -> {
            String selectedOption = exportOptions[which];
            Toast.makeText(getContext(), "Exporting data as " + selectedOption, Toast.LENGTH_SHORT).show();
            // TODO: Implement data export
        });
        builder.show();
    }

    private void showRestoreBackupDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Restore Backup");
        builder.setMessage("This will restore your data from the last backup. Current data may be overwritten. Continue?");
        builder.setPositiveButton("Restore", (dialog, which) -> {
            Toast.makeText(getContext(), "Restoring backup...", Toast.LENGTH_SHORT).show();
            // TODO: Implement restore backup
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showAboutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("About Gym Management");
        builder.setMessage("Version: 1.0.0\n\n" +
                "A comprehensive gym management solution for tracking members, " +
                "payments, attendance, and more.\n\n" +
                "© 2024 Gym Management App");
        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showLogoutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Logout");
        builder.setMessage("Are you sure you want to logout?");
        builder.setPositiveButton("Logout", (dialog, which) -> {
            // TODO: Clear user session
            // TODO: Navigate to Login Activity
            Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}