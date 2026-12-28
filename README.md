# ChaCuN

> The game engine for ChaCuN, a prehistoric tile-placement board game inspired by Carcassonne, written in Java.

## Overview

Players take turns placing tiles on a shared board and claiming forests, rivers and meadows with their occupants. This repository contains the game's data model and rules: which placements are legal, how areas connect, who controls them and how many points they earn. It does not include a graphical interface.

## Features

- **Board:** tile placement, rotation and legality checks
- **Areas:** forests, meadows and river systems that merge as tiles connect
- **Occupants:** pawns and huts that claim territory
- **Scoring:** points and majority control for each type of area
- **Message board:** a record of scoring events
- **Unit tests** for the main classes

## Tech Stack

Java 21, JUnit 5

## How to Run

The project is a library with tests, so there is no game to launch. To compile it:

```bash
git clone https://github.com/nehachak1/Carcassonne.git
cd Carcassonne
javac -d out $(find src -name "*.java")
```

To run the tests, open the folder in IntelliJ IDEA, mark `src` as sources, `test` as tests and `resources` as resources, then add JUnit 5 when prompted.

## Project Structure

```text
├── src/ch/epfl/chacun/     game engine
│   ├── Board.java          board state and legal placements
│   ├── Tile.java           tiles, with PlacedTile, TileSide and TileDecks
│   ├── Area.java           connected zones
│   ├── ZonePartition.java  merging of areas
│   ├── Points.java         scoring rules
│   └── MessageBoard.java   scoring events
├── test/ch/epfl/chacun/    unit tests
└── resources/              tile images
```

## Team

- Neha Chakraborty
- Noémie Egger

## Course Context

Built for **CS-108 Practice of Object-Oriented Programming** at EPFL.
