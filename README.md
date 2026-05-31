# ChaCuN

A Java implementation of **ChaCuN**, a tile-placement strategy board game developed as part of the EPFL CS-108 project. The project models the game's core mechanics, including tile placement, board management, zone connectivity, scoring, occupants, animals, and player interactions.

## Overview

ChaCuN is a turn-based strategy game in which players expand a shared board by placing tiles and claiming territories. As the game progresses, players compete to control areas, score points, and optimize their placement decisions.

This project focuses on the game engine and data model, implementing the rules and state transitions required to play the game correctly.

---

## Features

### Game Board Management
- Dynamic board expansion
- Tile placement validation
- Rotation handling
- Position tracking

### Tile System
- Multiple tile types
- Tile rotation support
- Side matching constraints
- Placement legality checks

### Zones and Areas
- Forest regions
- River regions
- Meadow regions
- Connected component tracking
- Area merging and partitioning

### Occupants
- Placement of player pieces
- Territory claiming
- Occupancy validation
- Scoring ownership tracking

### Scoring System
- Point computation
- Territory completion detection
- Player score tracking
- End-game scoring support

### Game Messaging
- Event notifications
- Score updates
- Game state messages

---

## Project Structure

```text
src/ch/epfl/chacun
├── Animal.java
├── Area.java
├── Board.java
├── Direction.java
├── MessageBoard.java
├── Occupant.java
├── PlacedTile.java
├── PlayerColor.java
├── Points.java
├── Pos.java
├── Rotation.java
├── Tile.java
├── TileDecks.java
├── TileSide.java
├── Zone.java
├── ZonePartition.java
├── ZonePartitions.java
├── TextMaker.java
└── Preconditions.java
```

### Main Components

| Component | Description |
|------------|-------------|
| Board | Stores the current game board and placed tiles |
| Tile | Represents individual game tiles |
| PlacedTile | Tile together with position and rotation |
| Zone | Represents a region contained on a tile |
| Area | Connected collection of zones |
| Occupant | Player pieces placed on the board |
| ZonePartition | Manages connected territories |
| Points | Score calculation utilities |
| MessageBoard | Game event and notification system |

---

## Testing

The project includes an extensive suite of unit tests covering:

- Tile placement
- Rotations
- Areas
- Zone partitions
- Occupants
- Scoring
- Board state management

Example test classes:

```text
AreaTest
TileTest
PlacedTileTest
ZoneTest
ZonePartitionTest
PointsTest
BoardTest
```

---

## Concepts Implemented

- Object-Oriented Design
- Immutable Data Structures
- Game State Management
- Connected Component Algorithms
- Graph-Based Territory Tracking
- Rule Validation
- Unit Testing

---

## Technologies

- Java
- JUnit
- IntelliJ IDEA

---

## Learning Objectives

This project explores:

- Software architecture for board games
- Modeling complex game rules
- Data structure design
- Territory and connectivity algorithms
- Test-driven development
- Object-oriented programming principles

---

## Authors

- Neha Chakraborty
- Noémie Egger

---

## Academic Context

Developed as part of the **CS-108 Practice of Object-Oriented Programming** course at EPFL.

The project implements the core mechanics and game engine of ChaCuN, emphasizing clean architecture, correctness, and maintainability.
