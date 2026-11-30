package places;

import characters.Ruler;
import java.util.ArrayList;

public class Kingdom extends Place {
    private final ArrayList<Ruler> rulers;

    public Kingdom(ArrayList<Ruler> rulers) {
        if (rulers == null) {
            throw new IllegalArgumentException("Список правителей не может быть null");
        }
        if (rulers.contains(null)) {
            throw new IllegalArgumentException("Список правителей не может содержать null");
        }

        this.rulers = new ArrayList<>(rulers);
    }

    public ArrayList<Ruler> getActiveRulers() {
        ArrayList<Ruler> activeRulers = new ArrayList<>();

        for (Ruler ruler : rulers) {
            if (ruler.isAlive()) {
                activeRulers.add(ruler);
            }
        }

        return activeRulers;
    }
}
