package daniel.sousa.pokemon_battle.exception;

public class NotYetImplementedException extends RuntimeException {
    public NotYetImplementedException(String feature) {
        super("The feature %s is not implement yet".formatted(feature));
    }
}
