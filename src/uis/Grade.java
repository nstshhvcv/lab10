package uis;

public class Grade {
    private final Student student;
    private final int value;

    public Grade(Student student, int value) {
        if (value < 2 || value > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }
        this.student = student;
        this.value = value;
    }

    public Student getStudent() {
        return student;
    }

    public int getValue() {
        return value;
    }
}
