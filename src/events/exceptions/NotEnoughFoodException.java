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
        return "На кухне не хватило угощения. Для подачи просили " + requestedPortions
            + " порций, а осталось только " + availablePortions + ".";
    }
}
