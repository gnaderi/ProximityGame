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

Console mode uses the required 100-by-100 field, ten players, and a two-metre proximity radius by default:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar
```

The simulation advances one game second per real second and prints a progress summary every 60 seconds. Because
movement is random, a complete game can take a long time. Provide custom field dimensions, player count, and an
optional proximity radius when you need a smaller demonstration field:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar 30 30 10 2
```

## Swing interface

Start the graphical interface with:

```bash
java -jar target/proximity-game-1.0-SNAPSHOT.jar --ui
```

The Swing interface provides:

- A field divided into one-metre-by-one-metre cells. A 100m × 100m field contains 10,000 cells.
- Responsive square cells that grow or shrink with the available window space.
- One shared horizontal and vertical scale, so the field never stretches or distorts.
- The complete configured field remains visible when the window is resized or maximized.
- A proximity circle around each active player.
- Player status, yellow cards, return countdown, and current position.
- Configurable field width, field height, player count, and proximity radius through **New Game...**.
- A scrolling event log for cards, temporary removals, returns, ejections, and the winner.
- Selectable `1×`, `5×`, `10×`, and `20×` simulation speeds, with `10×` selected by default.
- Start, Pause, Reset, and New Game controls.
- Elapsed game time and winner status.

Press **Start** to begin, **Pause** to stop advancing game time, or **Reset** to restart with the current settings.
Use **New Game...** to change the field or player configuration. Each visible grid cell always represents exactly one
square metre.

## Execution model

The game rules use one deterministic tick at a time and do not create player or referee threads. Each tick
represents one second of game time. All active players move before the referee checks proximity, so player IDs do
not determine whose old or new position is used. Swing changes the real-time interval between ticks according to
the selected speed, while console mode waits one real second between ticks.
