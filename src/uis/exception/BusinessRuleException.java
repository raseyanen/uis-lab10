package uis.exception;

/** Нарушено бизнес-правило (например, превышена допустимая нагрузка). */
public class BusinessRuleException extends UisException {
    public BusinessRuleException(String message) {
        super(message);
    }
}
