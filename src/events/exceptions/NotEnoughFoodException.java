package events.exceptions;

public class NotEnoughFoodException extends Exception {

    private final int availablePortions;
    private final int requestedPortions;

    public NotEnoughFoodException(int availablePortions, int requestedPortions) {
        this.availablePortions = availablePortions;
        this.requestedPortions = requestedPortions;
    }

    @Override
    public String getMessage() {
        return "Запрошенное число порций " + requestedPortions + " больше имеющегося количества " + availablePortions;
    }
}
