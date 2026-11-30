package events.rules;

import characters.Guest;

public interface AdmissionRule {
    boolean allows(Guest guest);
}
