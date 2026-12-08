package uis.service;

import java.util.ArrayList;
import java.util.List;
import uis.exception.BusinessRuleException;
import uis.model.Course;
import uis.model.Role;
import uis.model.Session;
import uis.model.Teacher;
import uis.model.WorkloadPlan;
import uis.repo.UniversityRepository;

/** Прецеденты учебной нагрузки. */
public class WorkloadService {
    private final UniversityRepository repository;

    public WorkloadService(UniversityRepository repository) {
        this.repository = repository;
    }

    /** Прецедент «Назначить учебную нагрузку» (включает «Проверить допустимую нагрузку»). */
    public WorkloadPlan assignCourse(Session session, int teacherId, String courseCode,
                                     int hours, String academicYear) {
        session.requireRole(Role.DEPARTMENT_HEAD);
        Teacher teacher = repository.findTeacher(teacherId);
        if (teacher == null || teacher.getDepartment() != session.getTeacher().getDepartment()) {
            throw new BusinessRuleException("Назначать нагрузку можно только сотрудникам своей кафедры");
        }
        Course course = repository.findCourse(courseCode);
        if (course == null) {
            throw new BusinessRuleException("Дисциплина «" + courseCode + "» не найдена");
        }
        WorkloadPlan plan = repository.findPlan(teacher, academicYear);
        if (plan == null) {
            plan = new WorkloadPlan(teacher, academicYear);
            repository.addPlan(plan);
        }
        checkLoadLimit(teacher, plan, hours);
        plan.addAssignment(course, hours);
        return plan;
    }

    /** Прецедент «Проверить допустимую нагрузку» (включаемый). */
    public void checkLoadLimit(Teacher teacher, WorkloadPlan plan, int extraHours) {
        int limit = teacher.getPosition().getMaxYearlyHours();
        if (plan.totalHours() + extraHours > limit) {
            throw new BusinessRuleException("Превышена допустимая нагрузка: "
                    + (plan.totalHours() + extraHours) + " ч при пределе " + limit + " ч");
        }
    }

    /** Прецедент «Подать план на утверждение». */
    public void submitPlan(Session session, String academicYear) {
        session.requireRole(Role.TEACHER, Role.DEPARTMENT_HEAD);
        findOwnPlan(session, academicYear).submit();
    }

    /** Прецедент «Просмотреть свой план нагрузки». */
    public WorkloadPlan getMyPlan(Session session, String academicYear) {
        session.requireRole(Role.TEACHER, Role.DEPARTMENT_HEAD);
        return findOwnPlan(session, academicYear);
    }

    /** Прецедент «Утвердить план нагрузки». */
    public void approvePlan(Session session, int teacherId, String academicYear) {
        session.requireRole(Role.DEPARTMENT_HEAD);
        Teacher teacher = repository.findTeacher(teacherId);
        if (teacher == null || teacher.getDepartment() != session.getTeacher().getDepartment()) {
            throw new BusinessRuleException("Утверждать планы можно только сотрудников своей кафедры");
        }
        WorkloadPlan plan = repository.findPlan(teacher, academicYear);
        if (plan == null) {
            throw new BusinessRuleException("План нагрузки не найден");
        }
        plan.approve();
    }

    /** Прецедент «Сформировать отчёт о нагрузке кафедры». */
    public List<String> departmentReport(Session session, String academicYear) {
        session.requireRole(Role.DEPARTMENT_HEAD);
        List<String> lines = new ArrayList<>();
        for (Teacher t : session.getTeacher().getDepartment().getTeachers()) {
            WorkloadPlan plan = repository.findPlan(t, academicYear);
            String data = plan == null ? "план отсутствует"
                    : plan.totalHours() + " ч, статус " + plan.getStatus();
            lines.add(t.getFullName() + ": " + data);
        }
        return lines;
    }

    private WorkloadPlan findOwnPlan(Session session, String academicYear) {
        WorkloadPlan plan = repository.findPlan(session.getTeacher(), academicYear);
        if (plan == null) {
            throw new BusinessRuleException("План нагрузки на " + academicYear + " ещё не сформирован");
        }
        return plan;
    }
}
