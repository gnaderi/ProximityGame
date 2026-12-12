# Proximity Game Exercise

A Java console simulation in which players move around a bounded field and receive penalties when they move too close to
another player.

## Game rules

- The playing area is 100 metres by 100 metres.
- The game starts with one referee and ten players.
- Each player starts at a random location and moves one metre every second.
- The moving player receives a yellow card when they move within two metres of another player.
- Two yellow cards temporarily remove a player from the field for ten seconds.
- A player may return after the first temporary removal but is permanently ejected after the next one.
- The last remaining player wins.

## Implementation

- `Playground` creates the referee and players and starts their threads.
- `Player` moves in one of four cardinal directions every second.
- `Referee` validates movement, applies penalties, handles re-entry, and identifies the winner.
- A player that leaves the field is returned to a random valid location without a penalty.
- The proximity radius is configurable and defaults to two metres.
- Running without arguments currently uses a 30-by-30 field with ten players.

## Build and test

```bash
mvn test
```

## Run

Compile the project, then start the console application:

```bash
java -cp target/classes com.gnaderi.proximitygame.Launcher
```
