package my_project.Exception;

// Хвърля се при опит за плащане на доставка без достатъчно пари в касата
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
