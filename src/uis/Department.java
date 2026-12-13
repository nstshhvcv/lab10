package uis;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private final String name;
    private final List<Teacher> teachers = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }
}
