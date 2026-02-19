package ctr.alt.gymapp.model;

public class PendingPayment {
    private String memberId;
    private String memberName;
    private int amount;
    private String dueDate;

    public PendingPayment(String memberId, String memberName, int amount, String dueDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.amount = amount;
        this.dueDate = dueDate;
    }

    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public int getAmount() { return amount; }
    public String getDueDate() { return dueDate; }

    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setAmount(int amount) { this.amount = amount; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
}