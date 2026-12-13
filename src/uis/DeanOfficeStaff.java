package uis;

public class DeanOfficeStaff {
    private final String name;

    public DeanOfficeStaff(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Report generateWorkloadReport(Department department) {
        Report report = new Report("Нагрузка: " + department.getName());
        for (Teacher teacher : department.getTeachers()) {
            report.addLine(teacher.getName() + ": " + teacher.getTotalHours() + " ч.");
        }
        return report;
    }

    // Прецедент «Сформировать отчёт по публикациям»
    public Report generatePublicationsReport(Department department) {
        Report report = new Report("Публикации: " + department.getName());
        for (Teacher teacher : department.getTeachers()) {
            report.addLine(teacher.getName() + ": публикаций " + teacher.getPublications().size());
        }
        return report;
    }
}
