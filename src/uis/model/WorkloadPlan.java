package uis.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uis.exception.BusinessRuleException;

/** Индивидуальный план учебной нагрузки преподавателя на учебный год. */
public class WorkloadPlan {
    private final Teacher teacher;
    private final String academicYear;
    private final List<TeachingAssignment> assignments = new ArrayList<>();
    private PlanStatus status = PlanStatus.DRAFT;

    public WorkloadPlan(Teacher teacher, String academicYear) {
        this.teacher = teacher;
        this.academicYear = academicYear;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public PlanStatus getStatus() {
        return status;
    }

    public List<TeachingAssignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    public int totalHours() {
        int sum = 0;
        for (TeachingAssignment a : assignments) {
            sum += a.getHours();
        }
        return sum;
    }

    public void addAssignment(Course course, int hours) {
        if (status == PlanStatus.APPROVED) {
            throw new BusinessRuleException("План уже утверждён, изменение невозможно");
        }
        assignments.add(new TeachingAssignment(course, hours));
    }

    public void submit() {
        if (status != PlanStatus.DRAFT) {
            throw new BusinessRuleException("На утверждение можно подать только черновик плана");
        }
        if (assignments.isEmpty()) {
            throw new BusinessRuleException("Нельзя подать пустой план");
        }
        status = PlanStatus.SUBMITTED;
    }

    public void approve() {
        if (status != PlanStatus.SUBMITTED) {
            throw new BusinessRuleException("Утвердить можно только план, поданный на утверждение");
        }
        status = PlanStatus.APPROVED;
    }
}
