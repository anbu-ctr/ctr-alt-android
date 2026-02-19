package ctr.alt.gymapp.model;

public class Payment {
    private int memberId;
    private String memberName;
    private double amount;
    private String paymentMode;
    private String paymentDate;
    private String notes;

    public Payment(int memberId, String memberName, double amount, String paymentMode, String paymentDate, String notes) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentDate = paymentDate;
        this.notes = notes;
    }

    // Getters
    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getNotes() {
        return notes;
    }
}
