package events.story;

public record GuestMourningEvent(String guestName, boolean offeredSupport) implements StoryEvent {
}
