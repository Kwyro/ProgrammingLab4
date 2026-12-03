package narrators;

import events.story.FeastStartedEvent;
import events.story.PortionsServedEvent;

public class DetailedNarrator extends StoryNarrator {
    @Override
    public String describeFeast(FeastStartedEvent event) {
        return "Начался свадебный пир. На него отвели " + event.days() + " дн.";
    }

    @Override
    protected String describePortions(PortionsServedEvent event) {
        return super.describePortions(event) + " На кухне осталось " + event.remainingPortions() + " порц.";
    }
}
