import characters.Guest;
import characters.King;
import characters.Queen;
import characters.Ruler;
import events.Feast;
import events.FeastStatus;
import events.exceptions.FeastAlreadyEndedException;
import events.exceptions.NotEnoughFoodException;
import events.rules.AdmissionRule;
import events.story.QueenDeathEvent;
import events.story.StoryEvent;
import events.story.StoryEventSink;
import java.util.List;
import java.util.Random;
import narrators.ConsoleStoryEventSink;
import narrators.DetailedNarrator;
import narrators.StoryNarrator;
import places.Kingdom;

public class Main {
    private static final int QUEEN_DEATH_PERCENT = 10;

    public static void main(String[] args) {
        Random random = new Random();
        StoryNarrator narrator = new DetailedNarrator();
        playStory(random, new ConsoleStoryEventSink(narrator));
    }

    private static void playStory(Random random, StoryEventSink eventSink) {
        RoyalFamilyScene family = new RoyalFamilyScene(random, eventSink);
        family.introduce();
        playWeddingFeast(family.feast, family.king);
        if (family.feast.getFeastStatus() == FeastStatus.GOES) {
            System.out.println("Гости остались за столом. Если ещё не разошлись, то и сейчас пируют.");
        }
        family.conclude();
    }

    private static void playWeddingFeast(Feast feast, King king) {
        System.out.println("На свадьбу стали сходиться гости.");
        feast.tryAddGuest(new Guest("Аркаша", 5, false, false, false));
        feast.tryAddGuest(new Guest("Михаил", 37, false, true, true));
        king.startFeast(feast);

        try {
            for (int requested : new int[]{4, 8}) {
                if (feast.getFeastStatus() != FeastStatus.GOES) {
                    break;
                }
                feast.servePortions(requested);
            }
            if (feast.getFeastStatus() == FeastStatus.GOES) {
                feast.finish();
            }
        } catch (NotEnoughFoodException e) {
            System.out.println(e.getMessage());
        }

        Guest lateGuest = new Guest("Владимир", 26, false, true, true);
        try {
            if (!feast.tryAddGuest(lateGuest)) {
                System.out.println(lateGuest.getName() + " остался за дверью.");
            }
        } catch (FeastAlreadyEndedException e) {
            System.out.println(lateGuest.getName() + " пришёл слишком поздно. " + e.getMessage() + ".");
        }
    }

    private static String activeRulersText(Kingdom kingdom) {
        StringBuilder text = new StringBuilder();
        for (Ruler ruler : kingdom.getActiveRulers()) {
            if (text.length() > 0) {
                text.append(" и ");
            }
            text.append(ruler.getRole().getTitle()).append(" ").append(ruler.getName());
        }
        return text.toString();
    }

    private static final class RoyalFamilyScene {
        private final King king = new King("Кайнд", 52, true, true, false);
        private final Queen queen;
        private final Kingdom kingdom;
        private final Feast feast;

        private RoyalFamilyScene(Random random, StoryEventSink eventSink) {
            int days = 3 + random.nextInt(5);
            int portions = 8 + random.nextInt(9);
            AdmissionRule admissionRule = new AdmissionRule() {
                @Override
                public boolean allows(Guest guest) {
                    return guest.isAlive();
                }
            };

            class QueenFateListener implements StoryEventSink {
                @Override
                public void publish(StoryEvent event) {
                    eventSink.publish(event);
                    if (event instanceof QueenDeathEvent) {
                        if (feast.getFeastStatus() == FeastStatus.GOES) {
                            feast.reactToQueenDeath();
                            feast.finish();
                        }
                    } else if (queen.isAlive() && random.nextInt(100) < QUEEN_DEATH_PERCENT) {
                        queen.die();
                    }
                }
            }

            StoryEventSink listener = new QueenFateListener();
            queen = new Queen("Джентл", 51, true, false, true, listener);
            kingdom = new Kingdom(List.of(king, queen));
            feast = new Feast(days, admissionRule, portions, listener);
        }

        private void introduce() {
            System.out.println("Однажды в одном королевстве правили " + activeRulersText(kingdom) + ".");
            queen.giveBirth("Брайт", king, true, true, true);
        }

        private void conclude() {
            if (queen.isAlive()) {
                System.out.println("Кайнд и Джентл продолжили править королевством.");
            } else {
                System.out.println("С тех пор в королевстве правил один " + activeRulersText(kingdom) + ".");
            }
        }
    }
}
