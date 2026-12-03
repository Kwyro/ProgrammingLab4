package events;

import characters.Guest;
import events.exceptions.FeastAlreadyEndedException;
import events.exceptions.NotEnoughFoodException;
import events.rules.AdmissionRule;
import events.story.FeastEndedEvent;
import events.story.FeastStartedEvent;
import events.story.GuestAdmittedEvent;
import events.story.PortionsServedEvent;
import events.story.StoryEventSink;
import java.util.ArrayList;
import java.util.UUID;

public class Feast {

    private final UUID id = UUID.randomUUID();
    private final int days;
    private int availablePortions;
    private final ArrayList<Guest> guests = new ArrayList<>();
    private FeastStatus feastStatus = FeastStatus.PREPARED;
    private final AdmissionRule admissionRule;
    private final StoryEventSink eventSink;

    public Feast(
        int days,
        AdmissionRule admissionRule,
        int availablePortions,
        StoryEventSink eventSink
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
        if (eventSink == null) {
            throw new IllegalArgumentException("Получатель событий не может быть null");
        }
        this.days = days;
        this.admissionRule = admissionRule;
        this.availablePortions = availablePortions;
        this.eventSink = eventSink;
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
            throw new IllegalArgumentException("Гость не может быть null");
        }
        if (feastStatus == FeastStatus.ENDED) {
            throw new FeastAlreadyEndedException();
        }
        if (guests.contains(guest) || !admissionRule.allows(guest)) {
            return false;
        }

        guests.add(guest);
        eventSink.publish(new GuestAdmittedEvent(guest.getName()));
        return true;
    }

    public void start(FeastStarter organizer) {
        if (organizer == null) {
            throw new IllegalArgumentException("Организатор пира не может быть null");
        }
        if (!organizer.canStartFeast()) {
            throw new IllegalStateException("Организатор не может начать пир");
        }
        if (feastStatus != FeastStatus.PREPARED) {
            throw new IllegalStateException("Пир уже начался или завершился");
        }
        
        feastStatus = FeastStatus.GOES;
        eventSink.publish(new FeastStartedEvent(days));
    }

    public void finish() {
        switch (feastStatus) {
            case ENDED -> throw new FeastAlreadyEndedException();
            case PREPARED -> throw new IllegalStateException("Пир ещё не начался");
            case GOES -> feastStatus = FeastStatus.ENDED;
        }
        eventSink.publish(new FeastEndedEvent(days));
    }

    public void reactToQueenDeath() {
        if (feastStatus != FeastStatus.GOES) {
            return;
        }

        for (Guest guest : guests) {
            if (guest.isAlive()) {
                eventSink.publish(guest.mournQueen());
            }
        }
    }

    public void servePortions(int requested) throws NotEnoughFoodException {
        if (requested <= 0) {
            throw new IllegalArgumentException("Запрошенное количество порций должно быть положительным");
        }
        if (feastStatus != FeastStatus.GOES) {
            throw new IllegalStateException("Угощение подают только во время пира");
        }
        if (requested > availablePortions) {
            throw new NotEnoughFoodException(availablePortions, requested);
        }

        availablePortions -= requested;
        eventSink.publish(new PortionsServedEvent(requested, availablePortions));
    }

    @Override
    public final boolean equals(Object obj) {
        return obj instanceof Feast feast && id.equals(feast.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Feast[days=" + days + ", status=" + feastStatus
            + ", guests=" + guests.size() + ", availablePortions=" + availablePortions + "]";
    }
}
