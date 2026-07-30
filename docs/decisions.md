# Project Decisions

A log of key decisions made throughout the project — architecture, design, and mechanics. Each entry records what was decided, why, and what alternatives were considered.

This file exists to give AI assistants and new contributors fast context on the reasoning behind the project's choices, so they don't have to be rediscovered or re-debated.

---

## [001] MVP scope: Player vs Bot instead of Player vs Player

**Decision:** The first playable version will be battles against AI bots, not real users.

**Why:** Simplifies the MVP significantly — no need for matchmaking, real-time sync, or waiting for an opponent. Allows the core battle loop to be built and validated first.

**Alternatives considered:**
- PvP from the start — discarded due to added complexity (WebSocket, lobby, turn sync)

**Status:** Decided

---

## [002] Pokemon data: PokeAPI as the single source of truth

**Decision:** All Pokemon data (stats, moves, types, sprites) is fetched from [PokeAPI v2](https://pokeapi.co/) at runtime. Only `pokeapi_id` is stored locally.

**Why:** Avoids maintaining a local Pokemon dataset. PokeAPI is free, reliable, and covers all generations.

**Alternatives considered:**
- Local database with all stats — discarded, too much data to maintain manually

**Status:** Decided

---

## [003] Generation 1 only for MVP

**Decision:** Only the original 151 Pokemon (Gen 1) are available for team building in the MVP.

**Why:** Keeps the scope manageable and avoids dealing with mechanics introduced in later generations (abilities, held items, fairy type, etc.).

**Alternatives considered:**
- All generations from the start — discarded, too broad for MVP

**Status:** Decided — Gen 2+ planned for a future phase

---

## [004] Pokemon level system

**Decision:** Each Pokemon has an individual level (1–100) stored per team slot. Level affects both the damage formula and HP calculation directly.

**Why:** Leveling is a core part of the Pokemon experience and will be the foundation for a future capture system where caught Pokemon start at their wild level.

**MVP scope:** Level is fixed at 50 for all Pokemon. The damage formula already accepts `Level` as a variable — switching to real levels requires no formula changes, only updating the value fed in.

**Future:** Level progression through battles and a Pokemon capture system where caught Pokemon come at their encountered level.

**Alternatives considered:**
- Fixed level 50 for all Pokemon — discarded in favor of a real level system that supports future expansion

**Status:** Decided — progression and capture mechanics deferred to a future phase

---

## [005] Damage formula: official Generation I

**Decision:** Use the official Gen I damage formula as the basis for damage calculation.

```
Damage = floor(floor((floor(2 × Level / 5 + 2) × Power × Atk / Def) / 50) + 2) × Modifier
Modifier = STAB × TypeEffectiveness × CriticalHit × Random
```

See [battle-system.md](./battle-system.md) for full details.

**Why:** Faithful to the games, well-documented, and uses real base stats from PokeAPI.

**Alternatives considered:**
- Simplified custom formula — discarded in favor of staying close to the source material

**Status:** Decided

---

## [006] Battle mechanics included in MVP

**Decision:** The following mechanics are included from the start:

- **STAB** — 1.5× damage when move type matches the attacker's type
- **Type effectiveness** — standard type chart (0×, 0.5×, 1×, 2×), combined for dual-type Pokemon
- **Critical hits** — Gen I speed-based threshold (`floor(Speed / 2)` out of 255)
- **Turn order** — determined by Speed stat; ties broken by coin flip

**Why:** These mechanics are core to what makes Pokemon battles feel authentic and are all derivable from PokeAPI data.

**Out of scope for MVP:** Status conditions, stat modifiers, PP, abilities, items, weather, mid-battle switching.

**Status:** Decided

---

## [007] Bot AI strategy

**Decision:** Not yet decided. Two options under consideration:

- **Random** — bot picks a random available move each turn. Simple to implement.
- **Greedy** — bot always picks the move that deals the most damage. Slightly more intentional.

**Recommendation:** Start with Random for MVP, upgrade to Greedy once the battle loop is working.

**Status:** Open
