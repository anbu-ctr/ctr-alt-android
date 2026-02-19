package ctr.alt.gymapp.model;

public class Transaction {
    private String memberName;
    private String planName;
    private String date;
    private int amount;
    private String paymentMode;
    private String status;
    private String type;
    private boolean isActive;

    public Transaction(String memberName, String planName, String date, int amount,
                       String paymentMode, String status, String type, boolean isActive) {
        this.memberName = memberName;
        this.planName = planName;
        this.date = date;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.status = status;
        this.type = type;
        this.isActive = isActive;
    }

    public String getMemberName() { return memberName; }
    public String getPlanName() { return planName; }
    public String getDate() { return date; }
    public int getAmount() { return amount; }
    public String getPaymentMode() { return paymentMode; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public boolean isActive() { return isActive; }

    public String getInitials() {
        String[] parts = memberName.split(" ");
        return parts.length >= 2 ?
                String.valueOf(parts[0].charAt(0)) + parts[1].charAt(0) :
                String.valueOf(memberName.charAt(0));
    }
}