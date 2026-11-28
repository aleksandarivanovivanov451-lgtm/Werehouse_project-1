package my_project.Exception;

//Базов клас за всички грешки в системата
public class WarehouseException extends RuntimeException {
    public WarehouseException(String message) {
        super(message);
    }
}
