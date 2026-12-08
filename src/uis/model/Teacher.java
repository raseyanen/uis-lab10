package uis.model;

/** Научно-педагогический работник (НПС) университета. */
public class Teacher {
    private final int id;
    private final String fullName;
    private final Position position;
    private final Department department;
    private AcademicDegree degree = AcademicDegree.NONE;
    private AcademicTitle title = AcademicTitle.NONE;
    private boolean active = true;

    public Teacher(int id, String fullName, Position position, Department department) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public Position getPosition() {
        return position;
    }

    public Department getDepartment() {
        return department;
    }

    public AcademicDegree getDegree() {
        return degree;
    }

    public AcademicTitle getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public void setDegree(AcademicDegree degree) {
        this.degree = degree;
    }

    public void setTitle(AcademicTitle title) {
        this.title = title;
    }

    public void dismiss() {
        this.active = false;
    }

    @Override
    public String toString() {
        return fullName + " (" + position.getTitle() + ", степень: " + degree.getTitle()
                + ", звание: " + title.getTitle() + ")";
    }
}
