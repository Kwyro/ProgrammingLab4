package characters;

public class Queen extends Ruler {
    // Королева

    public Queen(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        super(name, age, kind, brave, beautiful);
    }

    public Princess giveBirth(
        String daughterName,
        King father,
        CharacterTraits traits
    ) {
        if (!isAlive()) {
            throw new IllegalStateException("Королева не может родить ребёнка, потому что уже умерла");
        }
        if (traits == null) {
            throw new IllegalArgumentException("Черты персонада не могут быть равны null");
        }

        return new Princess(daughterName, 0, traits.kind(), traits.brave(), traits.beautiful(), father, this);
    }
}
