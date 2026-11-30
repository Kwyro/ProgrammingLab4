package events;

import characters.Guest;
import events.exceptions.NotEnoughFoodException;
import events.rules.AdmissionRule;
import java.util.ArrayList;

public class Feast {

    private final int days;
    private int availablePortions;
    private final ArrayList<Guest> guests = new ArrayList<>();
    private FeastStatus feastStatus = FeastStatus.PREPARED;
    private final AdmissionRule admissionRule;

    public Feast(
        int days, 
        AdmissionRule admissionRule,
        int availablePortions
    ) {
        if (days <= 0) {
            throw new IllegalArgumentException("Пир должен идти положительное число дней");
        }
        if (admissionRule == null) {
            throw new IllegalArgumentException("Правило приёма гостей не может быть null");
        }
        if (availablePortions < 0) {
            throw new IllegalArgumentException("Запасы порций не могут быть отрицательными");
        }
        this.days = days;
        this.admissionRule = admissionRule;
        this.availablePortions = availablePortions;
    }

    public ArrayList<Guest> getGuests() {
        return new ArrayList<>(guests);
    }

    public int getDays() {
        return days;
    }

    public FeastStatus getFeastStatus() {
        return feastStatus;
    }

    public int getAvailablePortions() {
        return availablePortions;
    }

    public boolean tryAddGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Гость не может быть равен null");
        }
        if (feastStatus == FeastStatus.ENDED) {
            throw new IllegalStateException("Пир уже завершён");
        }
        if (guests.contains(guest)) {
            return false;
        }
        if (!admissionRule.allows(guest)) {
            return false;
        }

        guests.add(guest);
        return true;
    }

    public void start(FeastStarter organizer) {
        if (organizer == null) {
            throw new IllegalArgumentException("Организатор пира не может быть равен null");
        }
        if (!organizer.canStartFeast()) {
            throw new IllegalStateException("Организатор не может начать пир");
        }
        if (feastStatus != FeastStatus.PREPARED) {
            throw new IllegalStateException("Пир не подготавливается");
        }
        
        feastStatus = FeastStatus.GOES;
    }

    public void finish() {
        switch (feastStatus) {
            case FeastStatus.ENDED -> throw new IllegalStateException("Пир уже завершён");
            case FeastStatus.PREPARED -> throw new IllegalStateException("Пир ещё не начался");
            case FeastStatus.GOES -> feastStatus = FeastStatus.ENDED;
        }
    }

    public void servePortions(int requested) throws NotEnoughFoodException {
        if (requested <= 0 ) {
            throw new IllegalArgumentException("Запрошенное количество порций должно быть положительным");
        }
        if (feastStatus != FeastStatus.GOES) {
            throw new IllegalStateException("Пир не идёт и порции не могут быть запрошены");
        }
        if (requested > availablePortions) {
            throw new NotEnoughFoodException(availablePortions, requested);
        }

        availablePortions -= requested;
    }
}