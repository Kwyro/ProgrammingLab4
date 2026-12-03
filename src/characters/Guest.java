package characters;

import events.story.GuestMourningEvent;

public class Guest extends Character {
    public Guest(String name, int age, boolean kind, boolean brave, boolean beautiful) {
        super(name, age, kind, brave, beautiful);
    }

    @Override
    public CharacterRole getRole() {
        return CharacterRole.GUEST;
    }

    public GuestMourningEvent mournQueen() {
        return new GuestMourningEvent(getName(), getTraits().brave());
    }
}
