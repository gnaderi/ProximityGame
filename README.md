# Proximity Game

A Java Swing simulation in which players move around a bounded field and receive penalties when they move too close to
another player.

## Game rules

- The playing area is 100 metres by 100 metres.
- The game starts with one referee and ten players.
- Each player starts at a random location and moves one metre every second.
- The moving player receives one yellow card when they move within two metres of another active player.
- Two yellow cards temporarily remove a player from the field for ten seconds.
- A player may return after the first temporary removal but is permanently ejected after the next one.
- The last remaining player wins.

## User interface

The Swing interface provides:

- A scaled view of the field and active player positions.
- A two-metre proximity circle around each active player.
- Player status, yellow cards, return countdown, and current position.
- Start, Pause, and Reset controls.
- Elapsed game time and winner status.

All simulation updates run from one Swing timer. The rules do not create worker threads or block the user-interface
thread with real sleeps. Each timer event represents one second of game time.

## Build and test

Use JDK 8 or newer and Maven:

```bash
mvn clean package
```

## Run

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar
```

Press **Start** to begin, **Pause** to stop advancing game time, or **Reset** to create a new game with random starting
positions.
