package daniel.sousa.pokemon_battle.client;

import daniel.sousa.pokemon_battle.dto.PokemonResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PokeApiClient {
    private RestClient restClient;

    public PokeApiClient() {
        this.restClient = RestClient.builder().baseUrl("https://pokeapi.co/api/v2").build();
    }

    public PokemonResponse getPokemon(Integer id) {
        return restClient.get()
                .uri("/pokemon/{id}", id)
                .retrieve()
                .body(PokemonResponse.class);
    }
}
