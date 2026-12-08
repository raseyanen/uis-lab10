package uis;

import java.util.List;
import uis.exception.UisException;
import uis.model.AcademicDegree;
import uis.model.AcademicTitle;
import uis.model.Account;
import uis.model.Course;
import uis.model.Department;
import uis.model.Position;
import uis.model.Publication;
import uis.model.Role;
import uis.model.Session;
import uis.model.Teacher;
import uis.model.WorkloadPlan;
import uis.repo.UniversityRepository;
import uis.service.AuthService;
import uis.service.ResearchService;
import uis.service.StaffService;
import uis.service.WorkloadService;

/** Демонстрационный сценарий «Университетская информационная система» (НПС). */
public class Main {
    private static final String YEAR = "2026/2027";

    public static void main(String[] args) {
        UniversityRepository repo = new UniversityRepository();
        repo.addAccount(new Account("hr", "hr", Role.HR_OFFICER, null));
        repo.addCourse(new Course("CS101", "Программная инженерия"));
        repo.addCourse(new Course("CS202", "Базы данных"));
        repo.addCourse(new Course("CS303", "Системное моделирование"));

        AuthService auth = new AuthService(repo);
        StaffService staff = new StaffService(repo);
        WorkloadService workload = new WorkloadService(repo);
        ResearchService research = new ResearchService(repo);

        step("Отдел кадров: вход, создание кафедры, приём сотрудников");
        Session hr = auth.login("hr", "hr");
        Department dept = staff.createDepartment(hr, "Кафедра информационных систем");
        Teacher ivanov = staff.hireTeacher(hr, "Иванов И.И.", Position.PROFESSOR, dept.getId(), "ivanov", "1");
        Teacher petrova = staff.hireTeacher(hr, "Петрова А.С.", Position.ASSISTANT, dept.getId(), "petrova", "2");
        staff.assignDegree(hr, ivanov.getId(), AcademicDegree.DOCTOR);
        staff.assignTitle(hr, ivanov.getId(), AcademicTitle.PROFESSOR);
        staff.assignDegree(hr, petrova.getId(), AcademicDegree.CANDIDATE);
        staff.appointHead(hr, dept.getId(), ivanov.getId());
        System.out.println(dept + ", заведующий: " + dept.getHead());
        System.out.println("Сотрудник: " + petrova);

        step("Заведующий кафедрой: назначение учебной нагрузки");
        Session head = auth.login("ivanov", "1");
        workload.assignCourse(head, petrova.getId(), "CS101", 300, YEAR);
        workload.assignCourse(head, petrova.getId(), "CS202", 400, YEAR);
        try {
            workload.assignCourse(head, petrova.getId(), "CS303", 300, YEAR);
        } catch (UisException e) {
            System.out.println("Отказ системы: " + e.getMessage());
        }
        workload.assignCourse(head, petrova.getId(), "CS303", 150, YEAR);

        step("Преподаватель: просмотр плана и подача на утверждение");
        Session teacher = auth.login("petrova", "2");
        WorkloadPlan plan = workload.getMyPlan(teacher, YEAR);
        System.out.println("План " + plan.getAcademicYear() + ": " + plan.totalHours()
                + " ч, статус " + plan.getStatus());
        workload.submitPlan(teacher, YEAR);
        try {
            workload.approvePlan(teacher, petrova.getId(), YEAR);
        } catch (UisException e) {
            System.out.println("Отказ системы: " + e.getMessage());
        }

        step("Заведующий: утверждение плана");
        workload.approvePlan(head, petrova.getId(), YEAR);
        System.out.println("Статус плана: " + workload.getMyPlan(teacher, YEAR).getStatus());

        step("Преподаватель: регистрация публикации с соавтором");
        Publication pub = research.registerPublication(teacher, "Моделирование Scrum и Kanban", 2026, "Вестник ВГУ");
        research.addCoauthor(teacher, pub.getId(), ivanov.getId());
        for (Publication p : research.getMyPublications(teacher)) {
            System.out.println("«" + p.getTitle() + "», " + p.getYear() + ", авторов: " + p.getAuthors().size());
        }

        step("Заведующий: отчёт о нагрузке кафедры");
        List<String> report = workload.departmentReport(head, YEAR);
        report.forEach(System.out::println);

        step("Попытка входа с неверным паролем");
        try {
            auth.login("petrova", "wrong");
        } catch (UisException e) {
            System.out.println("Отказ системы: " + e.getMessage());
        }
    }

    private static void step(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
