package uis.model;

/** Роль пользователя в системе (актёр на диаграмме прецедентов). */
public enum Role {
    TEACHER("Преподаватель"),
    DEPARTMENT_HEAD("Заведующий кафедрой"),
    HR_OFFICER("Сотрудник отдела кадров");

    private final String title;

    Role(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
