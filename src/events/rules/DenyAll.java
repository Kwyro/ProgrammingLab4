package events.rules;

import characters.Guest;

public class DenyAll implements AdmissionRule {
    @Override 
    public boolean allows(Guest guest) {
        return false;
    }
}
