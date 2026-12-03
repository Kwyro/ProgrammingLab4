package events.story;

public record PortionsServedEvent(int servedPortions, int remainingPortions) implements StoryEvent {
}
