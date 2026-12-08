package uis.model;

import uis.exception.AccessDeniedException;

/** Сеанс работы вошедшего в систему пользователя. */
public class Session {
    private final Account account;

    public Session(Account account) {
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

    public Role getRole() {
        return account.getRole();
    }

    public Teacher getTeacher() {
        return account.getOwner();
    }

    /** Проверяет, что роль пользователя входит в список допустимых. */
    public void requireRole(Role... allowed) {
        for (Role r : allowed) {
            if (r == account.getRole()) {
                return;
            }
        }
        throw new AccessDeniedException("Роль «" + account.getRole().getTitle()
                + "» не имеет права выполнять это действие");
    }
}
