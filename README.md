# Proximity Game

A Java simulation in which players move around a bounded field and receive penalties when they move too close to another
player. The same game engine supports console and Swing presentations.

## Game rules

- The playing area is 100 metres by 100 metres.
- The game starts with one referee and ten players.
- Each player starts at a random location and moves one metre every second.
- The moving player receives one yellow card when they move within two metres of another active player.
- Two yellow cards temporarily remove a player from the field for ten seconds.
- A player may return after the first temporary removal but is permanently ejected after the next one.
- The last remaining player wins.

## Build and test

Use JDK 8 or newer and Maven:

```bash
mvn clean package
```

## Console mode

Console mode remains the default. With no arguments, it uses a 30-by-30 field, ten players, and a two-metre proximity
radius:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar
```

Provide custom field dimensions, player count, and an optional proximity radius:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar 100 100 10 2
```

## Swing interface

Start the graphical interface with:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar --ui
```

The Swing interface provides:

- A scaled view of the field and active player positions.
- A two-metre proximity circle around each active player.
- Player status, yellow cards, return countdown, and current position.
- A scrolling event log for cards, temporary removals, returns, ejections, and the winner.
- Selectable `1×`, `5×`, `10×`, and `20×` simulation speeds, with `10×` selected by default.
- Start, Pause, and Reset controls.
- Elapsed game time and winner status.

Press **Start** to begin, **Pause** to stop advancing game time, or **Reset** to create a new game with random starting
positions.

## Execution model

The game rules use one deterministic tick at a time and do not create player or referee threads. Each tick
represents one second of game time. Swing changes the real-time interval between ticks according to the selected
speed, while console mode waits one real second between ticks.
