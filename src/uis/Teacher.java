package uis;

import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private final String name;
    private final List<Workload> workloads = new ArrayList<>();
    private final List<Gradebook> gradebooks = new ArrayList<>();
    private final List<String> publications = new ArrayList<>();

    public Teacher(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addWorkload(Workload workload) {
        workloads.add(workload);
    }

    // Прецедент «Просмотреть нагрузку»
    public List<Workload> getWorkloads() {
        return workloads;
    }

    public int getTotalHours() {
        return workloads.stream().mapToInt(Workload::getHours).sum();
    }

    public void enterGrade(Gradebook gradebook, Student student, int value) {
        if (!gradebooks.contains(gradebook)) {
            gradebooks.add(gradebook);
        }
        gradebook.addGrade(new Grade(student, value));
    }

    public void submitGradebook(Gradebook gradebook) {
        gradebook.submit();
    }

    // Прецедент «Зарегистрировать публикацию»
    public void registerPublication(String title) {
        publications.add(title);
    }

    public List<String> getPublications() {
        return publications;
    }
}
