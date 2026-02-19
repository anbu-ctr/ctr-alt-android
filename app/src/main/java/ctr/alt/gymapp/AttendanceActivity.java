package ctr.alt.gymapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import ctr.alt.gymapp.adapter.AttendanceAdapter;
import ctr.alt.gymapp.model.Member;

public class AttendanceActivity extends AppCompatActivity implements AttendanceAdapter.OnAttendanceChangeListener {

    private TextView tvSelectedDate, tvPresentCount, tvAbsentCount;
    private ImageView btnChangeDate, backButton;
    private RecyclerView rvAttendance;
    private MaterialButton btnSaveAttendance;

    private Calendar selectedCalendar = Calendar.getInstance();
    private SimpleDateFormat dateFormatter = new SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault());

    private AttendanceAdapter adapter;
    private List<Member> memberList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        initializeViews();
        setupMembers();
        setupRecyclerView();
        setupListeners();
        updateDateDisplay();
    }

    private void initializeViews() {
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        btnChangeDate = findViewById(R.id.btnChangeDate);
        tvPresentCount = findViewById(R.id.tvPresentCount);
        tvAbsentCount = findViewById(R.id.tvAbsentCount);
        rvAttendance = findViewById(R.id.rvAttendance);
        btnSaveAttendance = findViewById(R.id.btnSaveAttendance);
        backButton = findViewById(R.id.backButton);

    }

    private void setupMembers() {
        // Sample members - Replace with actual database query
        memberList = new ArrayList<>();
        memberList.add(new Member("John Doe", "9876543210", "Monthly Plan", true));
        memberList.add(new Member("Jane Smith", "9876543211", "Quarterly Plan", true));
        memberList.add(new Member("Mike Johnson", "9876543212", "Yearly Plan", false));
        memberList.add(new Member("Sarah Williams", "9876543213", "Monthly Plan", true));
        memberList.add(new Member("David Brown", "9876543214", "Monthly Plan", false));
        memberList.add(new Member("Emily Davis", "9876543215", "Quarterly Plan", true));
        memberList.add(new Member("Robert Taylor", "9876543216", "Monthly Plan", true));
        memberList.add(new Member("Lisa Anderson", "9876543217", "Yearly Plan", false));
    }

    private void setupRecyclerView() {
        adapter = new AttendanceAdapter(memberList, this);
        rvAttendance.setLayoutManager(new LinearLayoutManager(this));
        rvAttendance.setAdapter(adapter);

        // Initialize counts
        updateAttendanceCounts(0, memberList.size());
    }

    private void setupListeners() {
        btnChangeDate.setOnClickListener(v -> showDatePicker());

        btnSaveAttendance.setOnClickListener(v -> saveAttendance());
        backButton.setOnClickListener(v -> onBackPressed());
    }

    private void updateDateDisplay() {
        tvSelectedDate.setText(dateFormatter.format(selectedCalendar.getTime()));
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedCalendar.set(Calendar.YEAR, year);
                    selectedCalendar.set(Calendar.MONTH, month);
                    selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    updateDateDisplay();
                    // TODO: Load attendance for selected date from database
                    // loadAttendanceForDate(selectedCalendar);
                },
                selectedCalendar.get(Calendar.YEAR),
                selectedCalendar.get(Calendar.MONTH),
                selectedCalendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    @Override
    public void onAttendanceChanged(int presentCount, int absentCount) {
        updateAttendanceCounts(presentCount, absentCount);
    }

    private void updateAttendanceCounts(int presentCount, int absentCount) {
        tvPresentCount.setText(String.valueOf(presentCount));
        tvAbsentCount.setText(String.valueOf(absentCount));
    }

    private void saveAttendance() {
        List<Member> members = adapter.getMemberList();

        int presentCount = 0;
        for (Member member : members) {
            if (member.isActive()) {
                presentCount++;
            }
        }

        // TODO: Save to database
        // for (AttendanceMember member : members) {
        //     database.saveAttendance(member.getId(), selectedCalendar, member.isPresent());
        // }

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String dateString = dateFormat.format(selectedCalendar.getTime());

        Toast.makeText(this,
                "Attendance saved for " + dateString + "\n" +
                        "Present: " + presentCount + ", Absent: " + (members.size() - presentCount),
                Toast.LENGTH_LONG).show();

        finish();
    }
}