package ctr.alt.gymapp.model;

public class RecentPayment {
    private String memberId;
    private String memberName;
    private int amount;
    private String paymentDate;

    public RecentPayment(String memberId, String memberName, int amount, String paymentDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public int getAmount() { return amount; }
    public String getPaymentDate() { return paymentDate; }

    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setAmount(int amount) { this.amount = amount; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }
}