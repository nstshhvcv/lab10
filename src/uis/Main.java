package uis;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система (научно-педагогический состав) ===");

        Teacher teacher = AuthService.login("ivanova", "1234");
        System.out.println("Вход выполнен: " + teacher.getName());

        DepartmentHead head = new DepartmentHead("Петров П.П.");
        head.assignWorkload(teacher, "Программирование", 72);
        System.out.println("Общая нагрузка: " + teacher.getTotalHours() + " ч.");
        System.out.println("Дисциплин в нагрузке: " + teacher.getWorkloads().size());

        Gradebook gradebook = new Gradebook("Программирование");
        List<Student> students = AcademicOfficeGateway.receiveStudents();
        teacher.enterGrade(gradebook, students.get(0), 5);
        teacher.enterGrade(gradebook, students.get(1), 4);
        teacher.submitGradebook(gradebook);
        head.approveGradebook(gradebook);
        System.out.println("Ведомость: " + gradebook.getState() + ", оценок: " + gradebook.getGrades().size());

        teacher.registerPublication("Моделирование систем на UML");
        System.out.println("Публикаций зарегистрировано: " + teacher.getPublications().size());

        Department department = new Department("Кафедра информатики");
        department.addTeacher(teacher);
        DeanOfficeStaff dean = new DeanOfficeStaff("Сидорова С.С.");

        Report workloadReport = dean.generateWorkloadReport(department);
        Report publicationsReport = dean.generatePublicationsReport(department);
        try {
            Files.writeString(Path.of("report.txt"), workloadReport.exportToText(), StandardCharsets.UTF_8);
            Files.writeString(Path.of("publications-report.txt"), publicationsReport.exportToText(), StandardCharsets.UTF_8);
            System.out.println("Отчёты экспортированы в файлы: report.txt, publications-report.txt");
        } catch (IOException e) {
            System.out.println("Ошибка экспорта: " + e.getMessage());
        }
    }
}
