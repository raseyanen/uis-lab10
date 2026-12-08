package uis.service;

import uis.exception.BusinessRuleException;
import uis.model.Account;
import uis.model.AcademicDegree;
import uis.model.AcademicTitle;
import uis.model.Department;
import uis.model.Position;
import uis.model.Role;
import uis.model.Session;
import uis.model.Teacher;
import uis.repo.UniversityRepository;

/** Кадровые прецеденты: кафедры, приём, степени и звания, увольнение. Доступны отделу кадров. */
public class StaffService {
    private final UniversityRepository repository;

    public StaffService(UniversityRepository repository) {
        this.repository = repository;
    }

    /** Прецедент «Создать кафедру». */
    public Department createDepartment(Session session, String name) {
        session.requireRole(Role.HR_OFFICER);
        Department department = new Department(repository.nextId(), name);
        repository.addDepartment(department);
        return department;
    }

    /** Прецедент «Принять преподавателя на работу». */
    public Teacher hireTeacher(Session session, String fullName, Position position,
                               int departmentId, String login, String password) {
        session.requireRole(Role.HR_OFFICER);
        Department department = requireDepartment(departmentId);
        if (repository.findAccount(login) != null) {
            throw new BusinessRuleException("Логин «" + login + "» уже занят");
        }
        Teacher teacher = new Teacher(repository.nextId(), fullName, position, department);
        department.addTeacher(teacher);
        repository.addTeacher(teacher);
        repository.addAccount(new Account(login, password, Role.TEACHER, teacher));
        return teacher;
    }

    /** Прецедент «Присвоить учёную степень и звание» (степень). */
    public void assignDegree(Session session, int teacherId, AcademicDegree degree) {
        session.requireRole(Role.HR_OFFICER);
        requireTeacher(teacherId).setDegree(degree);
    }

    /** Прецедент «Присвоить учёную степень и звание» (звание). */
    public void assignTitle(Session session, int teacherId, AcademicTitle title) {
        session.requireRole(Role.HR_OFFICER);
        requireTeacher(teacherId).setTitle(title);
    }

    /** Прецедент «Назначить заведующего кафедрой». */
    public void appointHead(Session session, int departmentId, int teacherId) {
        session.requireRole(Role.HR_OFFICER);
        Department department = requireDepartment(departmentId);
        Teacher teacher = requireTeacher(teacherId);
        if (teacher.getDepartment() != department) {
            throw new BusinessRuleException("Заведующим может быть только сотрудник этой кафедры");
        }
        department.setHead(teacher);
        repository.findAccountByTeacher(teacher).setRole(Role.DEPARTMENT_HEAD);
    }

    /** Прецедент «Уволить преподавателя». */
    public void dismissTeacher(Session session, int teacherId) {
        session.requireRole(Role.HR_OFFICER);
        requireTeacher(teacherId).dismiss();
    }

    private Department requireDepartment(int id) {
        Department department = repository.findDepartment(id);
        if (department == null) {
            throw new BusinessRuleException("Кафедра с номером " + id + " не найдена");
        }
        return department;
    }

    private Teacher requireTeacher(int id) {
        Teacher teacher = repository.findTeacher(id);
        if (teacher == null) {
            throw new BusinessRuleException("Преподаватель с номером " + id + " не найден");
        }
        return teacher;
    }
}
