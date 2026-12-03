package narrators;

import events.story.BirthEvent;
import events.story.FeastEndedEvent;
import events.story.FeastStartedEvent;
import events.story.GuestAdmittedEvent;
import events.story.GuestMourningEvent;
import events.story.PortionsServedEvent;
import events.story.QueenDeathEvent;
import events.story.StoryEvent;

public abstract class StoryNarrator {
    public String describeEvent(StoryEvent event) {
        if (event instanceof GuestAdmittedEvent guest) {
            return "К свадебным гостям присоединился " + guest.guestName() + ".";
        }
        if (event instanceof FeastStartedEvent start) {
            return describeFeast(start);
        }
        if (event instanceof PortionsServedEvent served) {
            return describePortions(served);
        }
        if (event instanceof FeastEndedEvent end) {
            return "Пир длился " + end.days() + " дн. Когда он закончился, гости разошлись.";
        }
        if (event instanceof BirthEvent birth) {
            return describeBirth(birth);
        }
        if (event instanceof QueenDeathEvent death) {
            return "Королева " + death.queenName() + " умерла.";
        }
        if (event instanceof GuestMourningEvent mourning) {
            if (mourning.offeredSupport()) {
                return mourning.guestName() + " подошёл к королю и выразил соболезнования.";
            }
            return mourning.guestName() + " молча опустил голову.";
        }

        throw new IllegalArgumentException("Неизвестное событие");
    }

    public abstract String describeFeast(FeastStartedEvent event);

    protected String describePortions(PortionsServedEvent event) {
        return "Гостям подали " + event.servedPortions() + " порц. угощения.";
    }

    private String describeBirth(BirthEvent event) {
        return "Король " + event.fatherName() + " и королева " + event.motherName()
            + " стали родителями. У них родилась маленькая дочь по имени " + event.daughterName() + ". "
            + "Она была " + (event.traits().kind() ? "доброй" : "недоброй") + ", "
            + (event.traits().brave() ? "смелой" : "несмелой") + " и "
            + (event.traits().beautiful() ? "красивой" : "некрасивой") + ".";
    }
}
