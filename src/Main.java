import characters.Guest;
import characters.King;
import characters.Queen;
import characters.Ruler;
import events.Feast;
import events.FeastStatus;
import events.exceptions.NotEnoughFoodException;
import events.rules.AllowEveryone;
import events.story.StoryEventSink;
import java.util.List;
import java.util.Random;
import narrators.ConsoleStoryEventSink;
import narrators.DetailedNarrator;
import narrators.StoryNarrator;
import places.Kingdom;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        StoryNarrator narrator = new DetailedNarrator();
        playStory(random, new ConsoleStoryEventSink(narrator));
    }

    private static void playStory(Random random, StoryEventSink eventSink) {
        King king = new King("Кайнд", 52, true, true, false);
        Queen queen = new Queen("Джентл", 51, true, false, true, eventSink);
        Kingdom kingdom = new Kingdom(List.of(king, queen));

        int days = 3 + random.nextInt(5);
        int portions = 8 + random.nextInt(9);
        Feast feast = new Feast(days, new AllowEveryone(), portions, eventSink);
        playWeddingFeast(feast, king);

        System.out.println();
        System.out.println("Однажды в одном королевстве правили " + activeRulersText(kingdom) + ".");
        queen.giveBirth("Брайт", king, true, true, true);
        System.out.println("Прошло совсем немного времени.");
        queen.die();
        System.out.println("С тех пор в королевстве правил один " + activeRulersText(kingdom) + ".");
    }

    private static void playWeddingFeast(Feast feast, King king) {
        System.out.println("На свадьбу стали сходиться гости.");
        feast.tryAddGuest(new Guest("Аркаша", 5, false, false, false));
        feast.tryAddGuest(new Guest("Михаил", 37, false, false, true));
        king.startFeast(feast);

        try {
            feast.servePortions(4);
            feast.servePortions(8);
            feast.finish();
        } catch (NotEnoughFoodException e) {
            System.out.println(e.getMessage());
        }

        Guest lateGuest = new Guest("Владимир", 26, false, true, true);
        try {
            if (!feast.tryAddGuest(lateGuest)) {
                System.out.println(lateGuest.getName() + " остался за дверью.");
            }
        } catch (IllegalStateException e) {
            System.out.println(lateGuest.getName() + " пришёл слишком поздно. " + e.getMessage() + ".");
        }

        if (feast.getFeastStatus() == FeastStatus.GOES) {
            System.out.println("Гости остались за столом. Если ещё не разошлись, то и сейчас пируют.");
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
}
