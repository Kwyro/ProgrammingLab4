package characters;

import events.story.BirthEvent;
import events.story.QueenDeathEvent;
import events.story.StoryEventSink;

public class Queen extends Ruler {
    private final StoryEventSink eventSink;

    public Queen(String name, int age, boolean kind, boolean brave, boolean beautiful, StoryEventSink eventSink) {
        super(name, age, kind, brave, beautiful);

        if (eventSink == null) {
            throw new IllegalArgumentException("Получатель событий не может быть null");
        }

        this.eventSink = eventSink;
    }

    @Override
    public CharacterRole getRole() {
        return CharacterRole.QUEEN;
    }

    public Princess giveBirth(
        String daughterName,
        King father,
        boolean kind, boolean brave, boolean beautiful
    ) {
        if (!isAlive()) {
            throw new IllegalStateException("Королева не может родить ребёнка, потому что уже умерла");
        }

        Princess daughter = new Princess(daughterName, 0, kind, brave, beautiful, father, this);

        eventSink.publish(new BirthEvent(
            daughter.getFather().getName(),
            daughter.getMother().getName(),
            daughter.getName(),
            daughter.getTraits()
        ));

        return daughter;
    }

    @Override
    public void die() {
        super.die();
        eventSink.publish(new QueenDeathEvent(getName()));
    }
}
