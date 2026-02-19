package ctr.alt.gymapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import ctr.alt.gymapp.AddMemberActivity;
import ctr.alt.gymapp.HomeActivity;
import ctr.alt.gymapp.R;
import ctr.alt.gymapp.adapter.MembersAdapter;
import ctr.alt.gymapp.model.Member;

public class MembersFragment extends Fragment {

    private RecyclerView rvMembers;
    private EditText etSearch;
    private TextView btnAll, btnActive, btnExpired;
    private FloatingActionButton fabAddMember;
    private BottomNavigationView bottomNavigation;
    private MembersAdapter adapter;
    private List<Member> memberList;

    private String currentFilter = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_members, container, false);


        initializeViews(view);
        setupRecyclerView();
        setupFilterTabs();
        setupSearch();
        setupFAB();

        handleIncomingFilter();

        return view;
    }

    private void initializeViews(View view) {
        rvMembers = view.findViewById(R.id.rvMembers);
        etSearch = view.findViewById(R.id.etSearch);
        btnAll = view.findViewById(R.id.btnAll);
        btnActive = view.findViewById(R.id.btnActive);
        btnExpired = view.findViewById(R.id.btnExpired);
        fabAddMember = view.findViewById(R.id.fabAddMember);
        bottomNavigation = view.findViewById(R.id.bottomNavigation);
    }

    private void setupRecyclerView() {
        memberList = new ArrayList<>();
        memberList.add(new Member("John Doe", "9876543210", "Monthly Plan", true));
        memberList.add(new Member("Jane Smith", "9876543211", "Quarterly Plan", true));
        memberList.add(new Member("Mike Johnson", "9876543212", "Yearly Plan", false));
        memberList.add(new Member("Sarah Williams", "9876543213", "Monthly Plan", true));
        memberList.add(new Member("David Brown", "9876543214", "Monthly Plan", false));
        memberList.add(new Member("Emily Davis", "9876543215", "Quarterly Plan", true));
        memberList.add(new Member("Robert Taylor", "9876543216", "Monthly Plan", true));
        memberList.add(new Member("Lisa Anderson", "9876543217", "Yearly Plan", false));

        adapter = new MembersAdapter(memberList);
        rvMembers.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMembers.setAdapter(adapter);
    }

    private void setupFilterTabs() {
        btnAll.setOnClickListener(v -> selectTab(btnAll, "All"));
        btnActive.setOnClickListener(v -> selectTab(btnActive, "Active"));
        btnExpired.setOnClickListener(v -> selectTab(btnExpired, "Expired"));
    }

    private void selectTab(TextView selectedTab, String filter) {
        resetTab(btnAll);
        resetTab(btnActive);
        resetTab(btnExpired);

        selectedTab.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.bg_tab_selected));
        selectedTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white));

        currentFilter = filter;
        adapter.filter(filter);
    }

    private void resetTab(TextView tab) {
        tab.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.bg_tab_unselected));
        tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.gray_text));
    }

    private void handleIncomingFilter() {
        Intent intent = requireActivity().getIntent();
        if (intent != null && intent.hasExtra("FILTER_TYPE")) {
            String filterType = intent.getStringExtra("FILTER_TYPE");

            switch (filterType) {
                case "Active":
                    selectTab(btnActive, "Active");
                    break;
                case "Expired":
                    selectTab(btnExpired, "Expired");
                    break;
                default:
                    selectTab(btnAll, "All");
                    break;
            }
        } else {
            // Default to "All" if no filter is specified
            selectTab(btnAll, "All");
        }
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.search(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }


    private void setupFAB() {
        fabAddMember.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AddMemberActivity.class);
            startActivity(intent);
        });
    }}