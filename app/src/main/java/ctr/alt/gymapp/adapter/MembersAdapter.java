package ctr.alt.gymapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import ctr.alt.gymapp.R;
import ctr.alt.gymapp.model.Member;
import ctr.alt.gymapp.MemberDetailsActivity; // Import your details activity

public class MembersAdapter extends RecyclerView.Adapter<MembersAdapter.MemberViewHolder> {

    private List<Member> memberList;
    private List<Member> memberListFull;
    private Context context;

    public MembersAdapter(List<Member> memberList) {
        this.memberList = memberList;
        this.memberListFull = new ArrayList<>(memberList);
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_member, parent, false);
        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        Member member = memberList.get(position);
        holder.tvMemberName.setText(member.getName());
        holder.tvPhone.setText(member.getPhone());
        holder.tvPlan.setText(member.getPlan());

        if (member.isActive()) {
            holder.tvStatus.setText("Active");
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.green_text));
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_active);
        } else {
            holder.tvStatus.setText("Expired");
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.red_text));
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_expired);
        }

        // ===== NAVIGATION CODE STARTS HERE =====
        // Set click listener on the entire item view
        holder.itemView.setOnClickListener(v -> {
            // Create intent to navigate to MemberDetailsActivity
            Intent intent = new Intent(context, MemberDetailsActivity.class);

            // Pass member data through intent
            intent.putExtra("member_id", member.getId());
            intent.putExtra("member_name", member.getName());
            intent.putExtra("member_phone", member.getPhone());
            intent.putExtra("member_plan", member.getPlan());
            intent.putExtra("member_active", member.isActive());

            // You can also pass the entire member object if it implements Serializable
            // intent.putExtra("member", member);

            // Start the activity
            context.startActivity(intent);
        });
        // ===== NAVIGATION CODE ENDS HERE =====
    }

    @Override
    public int getItemCount() {
        return memberList.size();
    }

    public void filter(String filter) {
        memberList.clear();
        if (filter.equals("All")) {
            memberList.addAll(memberListFull);
        } else if (filter.equals("Active")) {
            for (Member member : memberListFull) {
                if (member.isActive()) {
                    memberList.add(member);
                }
            }
        } else if (filter.equals("Expired")) {
            for (Member member : memberListFull) {
                if (!member.isActive()) {
                    memberList.add(member);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void search(String query) {
        memberList.clear();
        if (query.isEmpty()) {
            memberList.addAll(memberListFull);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            for (Member member : memberListFull) {
                if (member.getName().toLowerCase().contains(lowerCaseQuery) ||
                        member.getPhone().contains(query)) {
                    memberList.add(member);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView tvMemberName, tvPhone, tvPlan, tvStatus;

        public MemberViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMemberName = itemView.findViewById(R.id.tvMemberName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            tvPlan = itemView.findViewById(R.id.tvPlan);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}