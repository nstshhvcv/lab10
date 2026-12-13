package uis;

public class DepartmentHead extends Teacher {
    private static final int MAX_HOURS = 900;

    public DepartmentHead(String name) {
        super(name);
    }

    public void assignWorkload(Teacher teacher, String discipline, int hours) {
        int total = teacher.getTotalHours();
        if (total + hours > MAX_HOURS) {
            throw new IllegalArgumentException("Превышена норма нагрузки");
        }
        teacher.addWorkload(new Workload(discipline, hours));
    }

    public void approveGradebook(Gradebook gradebook) {
        gradebook.approve();
    }
}
