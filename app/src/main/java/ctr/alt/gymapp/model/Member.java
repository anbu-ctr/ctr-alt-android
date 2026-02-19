package ctr.alt.gymapp.model;

public class Member {
    private String name;
    private String phone;
    private String plan;
    private boolean isActive;
    private int id;

    public Member(String name, String phone, String plan, boolean isActive) {
        this.name = name;
        this.phone = phone;
        this.plan = plan;
        this.isActive = isActive;
    }

    public Member(int id, String name, String phone, String plan, boolean isActive) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.plan = plan;
        this.isActive = isActive;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getPlan() {
        return plan;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean present) {
        isActive = isActive;
    }

    @Override
    public String toString() {
        return name + " - " + phone;
    }
}
