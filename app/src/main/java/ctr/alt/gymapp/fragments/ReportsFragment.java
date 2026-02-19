package ctr.alt.gymapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import ctr.alt.gymapp.AddMemberActivity;
import ctr.alt.gymapp.AddPaymentActivity;
import ctr.alt.gymapp.AttendanceActivity;
import ctr.alt.gymapp.MonthlyCollectionActivity;
import ctr.alt.gymapp.R;

/**
 * ReportsFragment - Shows dashboard/reports
 *
 * This fragment will contain your Dashboard activity content
 * Just move all the code from Dashboard to here
 */
public class ReportsFragment extends Fragment {

    private CardView cardTotalMembers, cardActiveMembers, cardMonthCollection, cardTodayAttendance;
    private MaterialButton btnAddMember, btnMarkAttendance, btnAddPayment;
    private TextView tvTotalMembersValue, tvActiveMembersValue, tvMonthCollectionValue, tvTodayAttendanceValue;
    private BottomNavigationView bottomNavigation;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reports, container, false);

        initializeViews(view);
        setClickListeners();
        loadDashboardData();

        return view;
    }

    private void initializeViews(View view) {

        cardTotalMembers = view.findViewById(R.id.cardTotalMembers);
        cardActiveMembers = view.findViewById(R.id.cardActiveMembers);
        cardMonthCollection = view.findViewById(R.id.cardMonthCollection);
        cardTodayAttendance = view.findViewById(R.id.cardTodayAttendance);

        tvTotalMembersValue = view.findViewById(R.id.tvTotalMembersValue);
        tvActiveMembersValue = view.findViewById(R.id.tvActiveMembersValue);
        tvMonthCollectionValue = view.findViewById(R.id.tvMonthCollectionValue);
        tvTodayAttendanceValue = view.findViewById(R.id.tvTodayAttendanceValue);

        btnAddMember = view.findViewById(R.id.btnAddMember);
        btnMarkAttendance = view.findViewById(R.id.btnMarkAttendance);
        btnAddPayment = view.findViewById(R.id.btnAddPayment);

        bottomNavigation = view.findViewById(R.id.bottomNavigation);
    }

    private void setClickListeners() {
        cardTotalMembers.setOnClickListener(v -> {
            if (getActivity() != null) {
                BottomNavigationView bottomNav = getActivity().findViewById(R.id.bottomNavigation);
                if (bottomNav != null) {
                    bottomNav.setSelectedItemId(R.id.nav_members);
                }
            }
        });

        // Switch to Members tab (Active members)
        cardActiveMembers.setOnClickListener(v -> {
            if (getActivity() != null) {
                BottomNavigationView bottomNav = getActivity().findViewById(R.id.bottomNavigation);
                if (bottomNav != null) {
                    bottomNav.setSelectedItemId(R.id.nav_members);
                }
            }
        });

        cardMonthCollection.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), MonthlyCollectionActivity.class);
            startActivity(intent);
        });

        cardTodayAttendance.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AttendanceActivity.class);
            startActivity(intent);
        });

        btnAddMember.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddMemberActivity.class);
            startActivity(intent);
        });

        btnMarkAttendance.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AttendanceActivity.class);
            startActivity(intent);
        });

        btnAddPayment.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddPaymentActivity.class);
            startActivity(intent);
        });
    }

    private void loadDashboardData() {
    }
}