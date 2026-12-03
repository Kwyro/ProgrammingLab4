package characters;

public enum CharacterRole {
    KING("король"),
    QUEEN("королева"),
    PRINCESS("принцесса"),
    GUEST("гость");

    private final String title;

    CharacterRole(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
