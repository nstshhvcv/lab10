package uis;

import java.util.List;

// Внешняя система «Учебный отдел»
public class AcademicOfficeGateway {
    public static List<Student> receiveStudents() {
        return List.of(new Student("Смирнов А."), new Student("Кузнецова Е."));
    }
}
