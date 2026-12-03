package events.story;

public record GuestAdmittedEvent(String guestName) implements StoryEvent {
}
