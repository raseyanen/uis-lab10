package uis.exception;

/** Неверный логин или пароль. */
public class AuthenticationException extends UisException {
    public AuthenticationException(String message) {
        super(message);
    }
}
