package characters;

import events.Feast;
import events.FeastStarter;

public class King extends Ruler implements FeastStarter {
    public King(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        super(name, age, kind, brave, beautiful);
    }

    @Override
    public CharacterRole getRole() {
        return CharacterRole.KING;
    }

    @Override
    public void startFeast(Feast feast) {
        feast.start(this);
    }

    @Override
    public boolean canStartFeast() {
        return isAlive();
    }
}
