package narrators;

import characters.Character;
import characters.Princess;
import events.Feast;
import events.FeastStatus;

public abstract class StoryNarrator {
    public String describeCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Персонаж не может быть равен null");
        }

        return character.getName() + 
               ", возраст: " + character.getAge() + ", " + (character.isAlive() ? "жив(а)" : "погиб(ла)") + '.' +
               "Черты: " + 
               (character.getTraits().kind() ? "добрый" : "не добрый") + ", " +
               (character.getTraits().brave() ? "смелый" : "не смелый") + ", " +
               (character.getTraits().beautiful() ? "красивый" : "не красивый") + ".";
    }
    public String describeFamily(Princess princess) {
        if (princess == null) {
            throw new IllegalArgumentException("Принцесса не может быть равна null");
        }

        return "Принцесса " + princess.getName() + " -- дочь короля " + princess.getFather().getName() + " и королевы " + princess.getMother().getName() + ".";
    }
    protected String statusText(FeastStatus feastStatus) {
        switch (feastStatus) {
            case FeastStatus.PREPARED -> {
                return "подготовлен";
            }
            case FeastStatus.GOES -> {
                return "идёт";
            }
            case FeastStatus.ENDED -> {
                return "завершён";
            }
            default -> {
                throw new IllegalArgumentException("Такого статуса пира не существует");
            }
        }

    }
    public abstract String describeFeast(Feast feast);
}
