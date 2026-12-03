package events.story;

import characters.CharacterTraits;

public record BirthEvent(
    String fatherName,
    String motherName,
    String daughterName,
    CharacterTraits traits
) implements StoryEvent {

}
