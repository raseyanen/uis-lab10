package uis.model;

/** Учётная запись пользователя системы. */
public class Account {
    private final String login;
    private final String password;
    private Role role;
    private final Teacher owner;

    /** @param owner преподаватель-владелец записи; null для сотрудника отдела кадров */
    public Account(String login, String password, Role role, Teacher owner) {
        this.login = login;
        this.password = password;
        this.role = role;
        this.owner = owner;
    }

    public String getLogin() {
        return login;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Teacher getOwner() {
        return owner;
    }

    public boolean checkPassword(String candidate) {
        return password.equals(candidate);
    }
}
