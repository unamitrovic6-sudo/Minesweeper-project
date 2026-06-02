# Minesweeper Project — Build & Run Guide

## Project Structure

```
minesweeper/
└── src/
    └── minesweeper/
        ├── model/
        │   ├── CellState.java          (Milestone 1 – enum)
        │   ├── GameOutcome.java         (Milestone 1 – enum)
        │   ├── Cell.java               (Milestone 1 – OOP)
        │   └── Board.java              (Milestone 1 – BFS, matrix logic)
        ├── datastructures/
        │   └── CoordinateQueue.java    (Milestone 1 – custom FIFO queue)
        ├── player/
        │   ├── Move.java               (Milestone 2 – telemetry data type)
        │   ├── NodeMove.java           (Milestone 2 – linked list node)
        │   ├── MyLinkedList.java       (Milestone 2 – custom singly linked list)
        │   └── Player.java             (Milestone 2 – automated bot)
        ├── simulation/
        │   └── GamesSimulator.java     (Milestone 2 – factory + mass simulation)
        └── analysis/
            ├── MatchSummary.java       (Milestone 3 – data model + Comparable)
            ├── MatchFactory.java       (Milestone 3 – CSV parser factory)
            ├── MatchDataset.java       (Milestone 3 – SortedSet + Streams)
            └── TestMatchesAnalysis.java (Milestone 3 – main entry point)
```

---

## How to Compile

Open a terminal in the `minesweeper/` directory.

```bash
# Compile all sources into the out/ directory
mkdir -p out
find src -name "*.java" | xargs javac -d out
```

---

## How to Run

### Step 1 — Run the Simulator (Milestone 2)
This generates `matches.csv` with 1000 matches.

```bash
java -cp out minesweeper.simulation.GamesSimulator
```

Expected output:
```
=== Minesweeper Mass Simulator ===
Board: 8x8  |  Mines: 6  |  Matches: 1000

  Completed  100 / 1000 matches  (V: 84 | D: 16)
  ...
Simulation complete!
  Victories : 873 (87.3%)
  Defeats   : 127 (12.7%)
  Results written to: matches.csv
```

### Step 2 — Run the Data Analysis (Milestone 3)
Reads `matches.csv` and prints the telemetry report.

```bash
java -cp out minesweeper.analysis.TestMatchesAnalysis
```

Expected output:
```
╔══════════════════════════════════════════════════╗
║       MINESWEEPER  TELEMETRY  REPORT             ║
╚══════════════════════════════════════════════════╝

  Dataset loaded: 1000 matches

┌─────────────────────────────────────────────────┐
│  1. BOT WIN-RATE OVERVIEW                       │
└─────────────────────────────────────────────────┘
  Overall win rate : 87.30%

┌─────────────────────────────────────────────────┐
│  2. AVERAGE CLICKS BY RESULT                    │
└─────────────────────────────────────────────────┘
  Avg clicks on VICTORY : 14.32
  Avg clicks on DEFEAT  :  3.21

┌─────────────────────────────────────────────────┐
│  3. MATCH WITH HIGHEST CLICK RATE               │
└─────────────────────────────────────────────────┘
  Match ID     : 42
  Bot Type     : RandomBot
  Result       : VICTORY
  Time (ms)    : 1
  Total Clicks : 18
  Click Rate   : 18.0000 clicks/ms

┌─────────────────────────────────────────────────┐
│  4. HALL OF FAME — FEWEST CLICKS                │
└─────────────────────────────────────────────────┘
  Match ID     : 7
  Bot Type     : RandomBot
  Result       : DEFEAT
  Time (ms)    : 0
  Total Clicks : 1

╔══════════════════════════════════════════════════╗
║              END OF REPORT                       ║
╚══════════════════════════════════════════════════╝
```

---

## Design Decisions & Notes

| Requirement | Implementation |
|---|---|
| `CoordinateQueue` — no java.util, no arrays | Singly-linked nodes via private static inner class `CoordinateNode` |
| `Board.revealCell` cascade — no recursion | Iterative BFS using `CoordinateQueue` |
| `MyLinkedList` — no ArrayList/LinkedList/arrays | Custom singly-linked list with `NodeMove` nodes |
| `MatchSummary` natural ordering | `implements Comparable<MatchSummary>` sorted by `timeMs` ascending |
| Dataset storage | `TreeSet<MatchSummary>` (SortedSet) with tie-breaking by matchId |
| Analytics | Java Streams API: `filter`, `mapToInt`, `average`, `max`, `min`, `count` |
