package daniel.sousa.pokemon_battle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class PokemonResponse {
    private Integer id;
    private String name;
    private Sprites sprites;
    private Stat[] stats;
    private Type[] types;

    private static class Sprites {
        @JsonProperty("back_default")
        private String backDefault;

        @JsonProperty("back_shiny")
        private String backShiny;

        @JsonProperty("front_default")
        private String frontDefault;

        @JsonProperty("front_shiny")
        private String frontShiny;

        public String getBackDefault() {
            return backDefault;
        }

        public void setBackDefault(String backDefault) {
            this.backDefault = backDefault;
        }

        public String getBackShiny() {
            return backShiny;
        }

        public void setBackShiny(String backShiny) {
            this.backShiny = backShiny;
        }

        public String getFrontDefault() {
            return frontDefault;
        }

        public void setFrontDefault(String frontDefault) {
            this.frontDefault = frontDefault;
        }

        public String getFrontShiny() {
            return frontShiny;
        }

        public void setFrontShiny(String frontShiny) {
            this.frontShiny = frontShiny;
        }
    }

    private static class Stat {
        @JsonProperty("base_stat")
        private Integer base;

        private Integer effort;

        @JsonProperty("name_stat")
        private String statName;

        @JsonProperty("stat")
        private void unpackStat(Map<String, String> stat) {
            this.statName = stat.get("name");
        }

        public Integer getBase() {
            return base;
        }

        public void setBase(Integer base) {
            this.base = base;
        }

        public Integer getEffort() {
            return effort;
        }

        public void setEffort(Integer effort) {
            this.effort = effort;
        }

        public String getStatName() {
            return statName;
        }

        public void setStatName(String statName) {
            this.statName = statName;
        }
    }

    private static class Type {
        private Integer slot;

        @JsonProperty("name_type")
        private String typeName;

        @JsonProperty("type")
        private void unpackType(Map<String, String> type) {
            this.typeName = type.get("name");
        }

        public Integer getSlot() {
            return slot;
        }

        public void setSlot(Integer slot) {
            this.slot = slot;
        }

        public String getTypeName() {
            return typeName;
        }

        public void setTypeName(String typeName) {
            this.typeName = typeName;
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public void setSprites(Sprites sprites) {
        this.sprites = sprites;
    }

    public Stat[] getStats() {
        return stats;
    }

    public void setStats(Stat[] stats) {
        this.stats = stats;
    }

    public Type[] getTypes() {
        return types;
    }

    public void setTypes(Type[] types) {
        this.types = types;
    }
}
