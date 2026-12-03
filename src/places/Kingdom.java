package places;

import characters.Ruler;
import java.util.ArrayList;
import java.util.List;

public class Kingdom extends Place {
    private final ArrayList<Ruler> rulers;

    public Kingdom(List<Ruler> rulers) {
        if (rulers == null) {
            throw new IllegalArgumentException("Список правителей не может быть null");
        }
        this.rulers = new ArrayList<>(rulers);
        if (this.rulers.contains(null)) {
            throw new IllegalArgumentException("Список правителей не может содержать null");
        }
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

    @Override
    public String toString() {
        return "Kingdom[rulers=" + rulers + "]";
    }
}
