package uis.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Кафедра. */
public class Department {
    private final int id;
    private final String name;
    private final List<Teacher> teachers = new ArrayList<>();
    private Teacher head;

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Teacher getHead() {
        return head;
    }

    public List<Teacher> getTeachers() {
        return Collections.unmodifiableList(teachers);
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void setHead(Teacher head) {
        this.head = head;
    }

    @Override
    public String toString() {
        return name;
    }
}
