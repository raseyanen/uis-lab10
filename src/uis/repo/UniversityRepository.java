package uis.repo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import uis.model.Account;
import uis.model.Course;
import uis.model.Department;
import uis.model.Publication;
import uis.model.Teacher;
import uis.model.WorkloadPlan;

/** Хранилище данных университета в памяти. */
public class UniversityRepository {
    private final Map<Integer, Teacher> teachers = new LinkedHashMap<>();
    private final Map<Integer, Department> departments = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final List<WorkloadPlan> plans = new ArrayList<>();
    private final Map<Integer, Publication> publications = new LinkedHashMap<>();
    private int nextId = 1;

    public int nextId() {
        return nextId++;
    }

    public void addTeacher(Teacher teacher) {
        teachers.put(teacher.getId(), teacher);
    }

    public Teacher findTeacher(int id) {
        return teachers.get(id);
    }

    public void addDepartment(Department department) {
        departments.put(department.getId(), department);
    }

    public Department findDepartment(int id) {
        return departments.get(id);
    }

    public void addCourse(Course course) {
        courses.put(course.getCode(), course);
    }

    public Course findCourse(String code) {
        return courses.get(code);
    }

    public void addAccount(Account account) {
        accounts.put(account.getLogin(), account);
    }

    public Account findAccount(String login) {
        return accounts.get(login);
    }

    public Account findAccountByTeacher(Teacher teacher) {
        for (Account a : accounts.values()) {
            if (a.getOwner() == teacher) {
                return a;
            }
        }
        return null;
    }

    public WorkloadPlan findPlan(Teacher teacher, String academicYear) {
        for (WorkloadPlan p : plans) {
            if (p.getTeacher() == teacher && p.getAcademicYear().equals(academicYear)) {
                return p;
            }
        }
        return null;
    }

    public void addPlan(WorkloadPlan plan) {
        plans.add(plan);
    }

    public void addPublication(Publication publication) {
        publications.put(publication.getId(), publication);
    }

    public Publication findPublication(int id) {
        return publications.get(id);
    }

    public List<Publication> findPublicationsOf(Teacher teacher) {
        List<Publication> result = new ArrayList<>();
        for (Publication p : publications.values()) {
            if (p.getAuthors().contains(teacher)) {
                result.add(p);
            }
        }
        return result;
    }
}
