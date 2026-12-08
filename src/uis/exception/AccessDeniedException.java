package uis.exception;

/** У роли пользователя нет прав на выполнение операции. */
public class AccessDeniedException extends UisException {
    public AccessDeniedException(String message) {
        super(message);
    }
}
