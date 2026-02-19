package ctr.alt.gymapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.List;

import ctr.alt.gymapp.R;
import ctr.alt.gymapp.model.Member;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

    private List<Member> memberList;
    private OnAttendanceChangeListener listener;

    public interface OnAttendanceChangeListener {
        void onAttendanceChanged(int presentCount, int absentCount);
    }

    public AttendanceAdapter(List<Member> memberList, OnAttendanceChangeListener listener) {
        this.memberList = memberList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AttendanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_member_attendance, parent, false);
        return new AttendanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttendanceViewHolder holder, int position) {
        Member member = memberList.get(position);
        holder.tvMemberName.setText(member.getName());
        holder.tvPlan.setText(member.getPlan());
        holder.switchAttendance.setChecked(member.isActive());

        holder.switchAttendance.setOnCheckedChangeListener((buttonView, isChecked) -> {
            member.setActive(isChecked);
            notifyAttendanceChange();
        });
    }

    @Override
    public int getItemCount() {
        return memberList.size();
    }

    private void notifyAttendanceChange() {
        int presentCount = 0;
        int absentCount = 0;

        for (Member member : memberList) {
            if (member.isActive()) {
                presentCount++;
            } else {
                absentCount++;
            }
        }

        if (listener != null) {
            listener.onAttendanceChanged(presentCount, absentCount);
        }
    }

    public List<Member> getMemberList() {
        return memberList;
    }

    static class AttendanceViewHolder extends RecyclerView.ViewHolder {
        TextView tvMemberName, tvPlan;
        SwitchMaterial switchAttendance;

        public AttendanceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMemberName = itemView.findViewById(R.id.tvMemberName);
            tvPlan = itemView.findViewById(R.id.tvPlan);
            switchAttendance = itemView.findViewById(R.id.switchAttendance);
        }
    }
}