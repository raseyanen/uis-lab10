package uis.exception;

/** Базовое исключение информационной системы университета. */
public class UisException extends RuntimeException {
    public UisException(String message) {
        super(message);
    }
}
