package uis.model;

/** Учёное звание. */
public enum AcademicTitle {
    NONE("нет"),
    ASSOCIATE_PROFESSOR("доцент"),
    PROFESSOR("профессор");

    private final String title;

    AcademicTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
