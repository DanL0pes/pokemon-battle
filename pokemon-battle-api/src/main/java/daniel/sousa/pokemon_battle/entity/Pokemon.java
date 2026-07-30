package daniel.sousa.pokemon_battle.entity;

import jakarta.persistence.*;

@Entity(name = "pokemon")
public class Pokemon {
    @Id
    @Column(name = "pokeapi_id")
    private Integer pokeapiId;
}
