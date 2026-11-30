package events.rules;

import characters.Guest;

public class AllowEveryone implements AdmissionRule {
    @Override 
    public boolean allows(Guest guest) {
        return true;
    }
}
