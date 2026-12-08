package uis.service;

import uis.exception.AuthenticationException;
import uis.model.Account;
import uis.model.Session;
import uis.repo.UniversityRepository;

/** Прецедент «Войти в систему». */
public class AuthService {
    private final UniversityRepository repository;

    public AuthService(UniversityRepository repository) {
        this.repository = repository;
    }

    public Session login(String login, String password) {
        Account account = repository.findAccount(login);
        if (account == null || !account.checkPassword(password)) {
            throw new AuthenticationException("Неверный логин или пароль");
        }
        return new Session(account);
    }
}
