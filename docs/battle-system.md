# Battle System Specification

## Overview

Turn-based battles between a player and an AI-controlled bot. Each side has a team of up to 6 Pokemon. The battle ends when all Pokemon on one side faint (HP reaches 0).

Pokemon data (stats, moves, types) is sourced from [PokeAPI v2](https://pokeapi.co/) at battle time — nothing is cached locally beyond the `pokeapi_id`.

---

## Battle Flow

```
1. Player starts a battle → system assigns a bot team
2. Each side sends out their first Pokemon
3. Repeat each turn:
   a. Player picks a move
   b. Bot picks a move
   c. Resolve turn order (by Speed)
   d. First attacker uses their move → damage applied
   e. If target faints, owner sends next Pokemon
   f. Second attacker uses their move (if still standing) → damage applied
   g. If target faints, owner sends next Pokemon
4. Battle ends when all Pokemon on one side have fainted
5. Result (win/loss) is recorded
```

---

## Damage Formula

Based on the [official Generation I formula](https://bulbapedia.bulbagarden.net/wiki/Damage):

```
Damage = floor(floor((floor(2 × Level / 5 + 2) × Power × Atk / Def) / 50) + 2) × Modifier
```

### Variables

| Variable | Source                                                                 |
|----------|------------------------------------------------------------------------|
| `Level`  | Fixed at **50** for MVP; will use the Pokemon's actual level (1–100) once the level system is implemented |
| `Power`  | `move.power` from PokeAPI (`/move/{id}`)                               |
| `Atk`    | Attacker's `attack` or `special-attack` base stat, depending on move category |
| `Def`    | Defender's `defense` or `special-defense` base stat, depending on move category |

> Moves with `damage_class: physical` use `attack / defense`.  
> Moves with `damage_class: special` use `special-attack / special-defense`.  
> Moves with `damage_class: status` deal no damage.

### Modifier

```
Modifier = STAB × TypeEffectiveness × CriticalHit × Random
```

| Factor            | Value                                                             |
|-------------------|-------------------------------------------------------------------|
| `STAB`            | `1.5` if move type matches attacker's type, `1.0` otherwise       |
| `TypeEffectiveness` | `2.0` (super effective), `1.0` (neutral), `0.5` (not very effective), `0.0` (immune) |
| `CriticalHit`     | `2.0` on critical hit, `1.0` otherwise (see below)               |
| `Random`          | A random factor between `0.85` and `1.00` (uniform distribution) |

---

## Type Effectiveness

Uses the standard type chart. Multipliers are applied per defending type — if the defending Pokemon has two types, multiply both:

```
TypeEffectiveness = multiplier(moveType → type1) × multiplier(moveType → type2)
```

Possible combined values: `0.0`, `0.25`, `0.5`, `1.0`, `2.0`, `4.0`.

The type chart data is available via PokeAPI at `/type/{name}` under `damage_relations`.

---

## Critical Hits

Based on Generation I mechanics (speed-based threshold):

```
CriticalHitThreshold = floor(AttackerSpeed / 2)
Roll = random integer from 0 to 255
Critical = Roll < CriticalHitThreshold
```

If critical: `CriticalHit = 2.0`, otherwise `1.0`.

> In Gen I, critical hits also ignore stat modifiers. For MVP this detail can be skipped — just apply the 2× multiplier.

---

## Turn Order

The Pokemon with the higher **Speed** stat attacks first.

```
if attacker.speed > defender.speed → attacker goes first
if attacker.speed < defender.speed → defender goes first
if attacker.speed == defender.speed → coin flip (random 50/50)
```

---

## HP

Pokemon HP for battle is calculated from the base stat using the standard formula:

```
HP = floor(2 × BaseHP × Level / 100) + Level + 10
```

A Pokemon **faints** when its current HP reaches 0. HP does not carry over between battles.

---

## Bot AI

The bot strategy for MVP is **not yet decided**. Two options:

### Option A — Random
The bot picks one of its available moves at random each turn.

- Simple to implement
- Unpredictable, but not challenging

### Option B — Greedy (max damage)
The bot evaluates all available moves and picks the one that would deal the most damage against the current opposing Pokemon (using the damage formula with no random factor for evaluation).

- Slightly more complex
- Feels more intentional — the bot actually tries to win
- Still beatable, since it ignores defensive plays or future turns

> **Recommendation:** start with Random for the MVP, upgrade to Greedy once the battle loop is working.

---

## Moves

- Each Pokemon in a team has **1 to 4 assigned moves** (set during team building).
- Moves are fetched from PokeAPI at `/move/{id}`.
- Only moves with `damage_class: physical` or `damage_class: special` deal damage.
- Status moves (`damage_class: status`) are out of scope for MVP.

---

## Out of Scope (MVP)

The following mechanics are intentionally excluded for now:

- Status conditions (burn, paralysis, sleep, etc.)
- Stat modifiers (moves that raise/lower attack, defense, etc.)
- PP (move uses) — moves have unlimited uses per battle
- Items / held items
- Abilities
- Weather effects
- Pokemon switching mid-battle (player cannot swap during a turn)
