public interface Tile {
    char getCharacter();
    String getType();
    default void action() {
        // Not used, but included to illustrate extensibility
    }
}
