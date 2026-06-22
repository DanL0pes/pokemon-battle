package daniel.sousa.pokemon_battle.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String entity, Object id) {
        super("%s with id '%s' not found".formatted(entity, id));
    }
}
