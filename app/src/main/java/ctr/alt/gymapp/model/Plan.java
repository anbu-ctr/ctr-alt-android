package ctr.alt.gymapp.model;

public class Plan {
    private String name;
    private int durationMonth;

    public Plan(String name, int durationMonths) {
        this.name = name;
        this.durationMonth = durationMonths;
    }

    public int getDurationMonth() {
        return durationMonth;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
