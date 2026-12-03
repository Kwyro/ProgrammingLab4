package narrators;

import events.story.FeastStartedEvent;

public class BriefNarrator extends StoryNarrator {
    @Override
    public String describeFeast(FeastStartedEvent event) {
        return "Начался свадебный пир.";
    }
}
