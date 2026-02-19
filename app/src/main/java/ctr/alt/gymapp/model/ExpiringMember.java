package ctr.alt.gymapp.model;

public class ExpiringMember {
    private String memberId;
    private String memberName;
    private String planName;
    private String expiryDate;

    public ExpiringMember(String memberId, String memberName, String planName, String expiryDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.planName = planName;
        this.expiryDate = expiryDate;
    }

    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public String getPlanName() { return planName; }
    public String getExpiryDate() { return expiryDate; }

    public void setMemberId(String memberId) { this.memberId = memberId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}