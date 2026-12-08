package uis.model;

/** Учёная степень. */
public enum AcademicDegree {
    NONE("нет"),
    CANDIDATE("кандидат наук"),
    DOCTOR("доктор наук");

    private final String title;

    AcademicDegree(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
