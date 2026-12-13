package uis;

import java.util.ArrayList;
import java.util.List;

public class Gradebook {
    public enum State { DRAFT, SUBMITTED, APPROVED }

    private final String course;
    private final List<Grade> grades = new ArrayList<>();
    private State state = State.DRAFT;

    public Gradebook(String course) {
        this.course = course;
    }

    public void addGrade(Grade grade) {
        if (state != State.DRAFT) {
            throw new IllegalStateException("Ведомость не в состоянии черновика");
        }
        grades.add(grade);
    }

    public void submit() {
        if (state != State.DRAFT) {
            throw new IllegalStateException("Ведомость уже отправлена");
        }
        state = State.SUBMITTED;
    }

    public void approve() {
        if (state != State.SUBMITTED) {
            throw new IllegalStateException("Утверждать можно только отправленную ведомость");
        }
        state = State.APPROVED;
    }

    public State getState() {
        return state;
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public String getCourse() {
        return course;
    }
}
