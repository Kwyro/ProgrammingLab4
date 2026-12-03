package characters;

public class Queen extends Ruler {
    // Королева

    public Queen(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        super(name, age, kind, brave, beautiful);
    }

    public Princess giveBirth(
        String daughterName,
        King father,
        boolean kind, boolean brave, boolean beautiful
    ) {
        if (!isAlive()) {
            throw new IllegalStateException("Королева не может родить ребёнка, потому что уже умерла");
        }
        
        return new Princess(daughterName, 0, kind, brave, beautiful, father, this);
    }
}
