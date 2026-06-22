package daniel.sousa.pokemon_battle.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("Email '%s' is already in use".formatted(email));
    }
}
