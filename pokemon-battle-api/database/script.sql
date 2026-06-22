CREATE TABLE pokemon (
    pokeapi_id INT NOT NULL,
    PRIMARY KEY (pokeapi_id)
);

CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE team (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    user_id INT NOT NULL,
    CONSTRAINT fk_team_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE team_pokemon (
    team_id INT NOT NULL,
    pokeapi_id INT NOT NULL,
    slot SMALLINT NOT NULL CHECK (slot BETWEEN 1 AND 6),
    PRIMARY KEY (team_id, slot),
    CONSTRAINT fk_tp_team FOREIGN KEY (team_id) REFERENCES team(id),
    CONSTRAINT fk_tp_pokemon FOREIGN KEY (pokeapi_id) REFERENCES pokemon(pokeapi_id)
);

CREATE TABLE team_pokemon_move (
    team_id INT NOT NULL,
    slot SMALLINT NOT NULL,
    move_pokeapi_id INT NOT NULL,
    move_slot SMALLINT NOT NULL CHECK (move_slot BETWEEN 1 AND 4),
    PRIMARY KEY (team_id, slot, move_slot),
    CONSTRAINT fk_tpm_team_pokemon FOREIGN KEY (team_id, slot) REFERENCES team_pokemon(team_id, slot)
);

-- Pokémon da Geração 1
-- pokeapi_id corresponde ao número da Pokédex e ao ID na PokeAPI
-- Ex.: https://pokeapi.co/api/v2/pokemon/25 → Pikachu

INSERT INTO pokemon (pokeapi_id) VALUES
(1),(2),(3),(4),(5),(6),(7),(8),(9),(10),
(11),(12),(13),(14),(15),(16),(17),(18),(19),(20),
(21),(22),(23),(24),(25),(26),(27),(28),(29),(30),
(31),(32),(33),(34),(35),(36),(37),(38),(39),(40),
(41),(42),(43),(44),(45),(46),(47),(48),(49),(50),
(51),(52),(53),(54),(55),(56),(57),(58),(59),(60),
(61),(62),(63),(64),(65),(66),(67),(68),(69),(70),
(71),(72),(73),(74),(75),(76),(77),(78),(79),(80),
(81),(82),(83),(84),(85),(86),(87),(88),(89),(90),
(91),(92),(93),(94),(95),(96),(97),(98),(99),(100),
(101),(102),(103),(104),(105),(106),(107),(108),(109),(110),
(111),(112),(113),(114),(115),(116),(117),(118),(119),(120),
(121),(122),(123),(124),(125),(126),(127),(128),(129),(130),
(131),(132),(133),(134),(135),(136),(137),(138),(139),(140),
(141),(142),(143),(144),(145),(146),(147),(148),(149),(150),
(151);
