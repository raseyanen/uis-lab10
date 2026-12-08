package uis.model;

/** Назначение преподавателю учебной нагрузки по дисциплине. */
public class TeachingAssignment {
    private final Course course;
    private final int hours;

    public TeachingAssignment(Course course, int hours) {
        this.course = course;
        this.hours = hours;
    }

    public Course getCourse() {
        return course;
    }

    public int getHours() {
        return hours;
    }
}
