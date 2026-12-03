package narrators;

import events.story.StoryEvent;
import events.story.StoryEventSink;

public class ConsoleStoryEventSink implements StoryEventSink {
    private final StoryNarrator narrator;

    public ConsoleStoryEventSink(StoryNarrator narrator) {
        if (narrator == null) {
            throw new IllegalArgumentException("Рассказчик не может быть null");
        }

        this.narrator = narrator;
    }

    @Override
    public void publish(StoryEvent event) {
        System.out.println(narrator.describeEvent(event));
    }
}
