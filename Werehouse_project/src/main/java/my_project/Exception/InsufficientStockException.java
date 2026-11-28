package my_project.Exception;

// Хвърля се при опит за изписване на повече стока, отколкото има в склада
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}
