package characters;

public abstract class Character {
    private String name;
    private int age;
    private final CharacterTraits traits;

    protected Character(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        this.name = name;
        this.age = age;
        this.traits = new CharacterTraits(kind, brave, beautiful);
    }

    protected String getName() {
        return name;
    }

    protected int getAge() {
        return age;
    }

    protected CharacterTraits getTraits() {
        return traits;
    }
}
