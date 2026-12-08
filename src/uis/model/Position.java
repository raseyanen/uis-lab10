package uis.model;

/** Должность научно-педагогического работника и предельная годовая нагрузка (часы). */
public enum Position {
    ASSISTANT("Ассистент", 900),
    SENIOR_LECTURER("Старший преподаватель", 850),
    ASSOCIATE_PROFESSOR("Доцент", 800),
    PROFESSOR("Профессор", 700);

    private final String title;
    private final int maxYearlyHours;

    Position(String title, int maxYearlyHours) {
        this.title = title;
        this.maxYearlyHours = maxYearlyHours;
    }

    public String getTitle() {
        return title;
    }

    public int getMaxYearlyHours() {
        return maxYearlyHours;
    }
}
