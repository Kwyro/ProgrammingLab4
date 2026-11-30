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

    protected String getName() {
        return name;
    }

    protected int getAge() {
        return age;
    }

    protected CharacterTraits getTraits() {
        return traits;
    }

    public boolean isAlive() {
        return alive;
    }

    public void die() {
        if (!alive) {
            throw new IllegalStateException("Персонаж уже мёртв");
        }
        alive = false;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Character character) {
            return character.id.equals(id);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    
}
