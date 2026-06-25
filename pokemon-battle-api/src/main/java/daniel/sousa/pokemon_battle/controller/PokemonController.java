package daniel.sousa.pokemon_battle.controller;

import daniel.sousa.pokemon_battle.client.PokeApiClient;
import daniel.sousa.pokemon_battle.dto.PokemonResponse;
import daniel.sousa.pokemon_battle.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {
    private final PokeApiClient pokeApiClient;

    public PokemonController(PokeApiClient pokeApiClient) {
        this.pokeApiClient = pokeApiClient;
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> getPokemonById(
            @PathVariable Integer id,
            @AuthenticationPrincipal User LoggedUser
    ) {
        return ResponseEntity.ok(pokeApiClient.getPokemon(id));
    }
}
