package events.story;

public interface StoryEventSink {
    void publish(StoryEvent event);
}
