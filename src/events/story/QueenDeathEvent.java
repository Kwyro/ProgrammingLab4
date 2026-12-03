package events.story;

public record QueenDeathEvent(
    String queenName
) implements StoryEvent {

}
