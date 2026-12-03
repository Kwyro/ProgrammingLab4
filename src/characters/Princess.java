package characters;

public class Princess extends Character {
    private final King father;
    private final Queen mother;

    public Princess(String name, int age, boolean kind, boolean brave, boolean beautiful, King father, Queen mother) {
        super(name, age, kind, brave, beautiful);
        
        if (father == null) {
            throw new IllegalArgumentException("Отец не может быть null");
        }
        if (mother == null) {
            throw new IllegalArgumentException("Мать не может быть null");
        }

        this.father = father;
        this.mother = mother;
    }

    public Queen getMother() {
        return mother;
    }

    public King getFather() {
        return father;
    }

    @Override
    public CharacterRole getRole() {
        return CharacterRole.PRINCESS;
    }
}
