package characters;

import java.util.UUID;

public abstract class Character {
    private final UUID id = UUID.randomUUID();

    private final String name;
    private boolean alive = true;
    private final int age;
    private final CharacterTraits traits;

    protected Character(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        if (name == null) {
            throw new IllegalArgumentException("Имя не может быть null");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        
        this.name = name;
        this.age = age;
        this.traits = new CharacterTraits(kind, brave, beautiful);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public CharacterTraits getTraits() {
        return traits;
    }

    public boolean isAlive() {
        return alive;
    }

    public abstract CharacterRole getRole();

    public void die() {
        if (!alive) {
            throw new IllegalStateException("Персонаж уже мёртв");
        }
        alive = false;
    }

    @Override
    public final boolean equals(Object obj) {
        return obj instanceof Character character && id.equals(character.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return getRole().getTitle() + " [name=" + name + ", age=" + age
            + ", alive=" + alive + ", traits=" + traits + "]";
    }
}
