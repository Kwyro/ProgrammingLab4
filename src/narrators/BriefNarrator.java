package narrators;

import events.Feast;

public class BriefNarrator extends StoryNarrator {

    @Override
    public String describeFeast(Feast feast) {
        if (feast == null) {
            throw new IllegalArgumentException("Пир не может быть null");
        }

        return "Пир " + statusText(feast.getFeastStatus()) + ".";
    }
}
