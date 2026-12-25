# OOP Assignment 1 — FootballPlayer & Team (Variant 8)

IT 2610 Object-Oriented Programming (Java) — Assignment 1: Classes and Methods.

## Overview

The program models a football squad management system with two core classes:

- **`FootballPlayer`** — main entity class with an auto-incremented `id`, `name`, `position` (`GK`, `DEF`, `MID`, `FWD`), `goals`, `marketValue`, and `injured` status. Includes input validation (`IllegalArgumentException`), overloaded constructors (`this(...)`), `toString()`, and behaviour methods (`scoreGoal()`, `updateMarketValue()`, `markInjured()`, `recover()`, `isAvailable()`).
- **`Team`** — container class storing `FootballPlayer` objects in a fixed-capacity array. Supports adding, removing by ID, searching by ID or name, statistics (`averageMarketValue()`, `totalGoals()`, `getTopScorer()`), filtering (`getAvailablePlayers()`), and empty/full array handling.
- **`Main`** — demonstrates all features of both classes without user input, including `try/catch` validation handling.
- **`FootballPlayerTest`** — standalone test class with 15 `PASS`/`FAIL` checks covering normal, boundary, and invalid cases.

## How to Run

### Using Terminal
```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
java -cp out FootballPlayerTest
```

### Using IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA.
2. Mark `src` as **Sources Root** if not already marked.
3. Run `Main.main()` to see the full demonstration.
4. Run `FootballPlayerTest.main()` to execute all unit checks.
