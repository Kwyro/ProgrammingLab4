package events.exceptions;

public class FeastAlreadyEndedException extends IllegalStateException {
    @Override
    public String getMessage() {
        return "Пир уже завершён";
    }
}
