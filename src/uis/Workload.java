package uis;

public class Workload {
    private final String discipline;
    private final int hours;

    public Workload(String discipline, int hours) {
        this.discipline = discipline;
        this.hours = hours;
    }

    public String getDiscipline() {
        return discipline;
    }

    public int getHours() {
        return hours;
    }
}
