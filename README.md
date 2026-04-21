# Coding Contest & Leaderboard System

## Project Structure
```
ContestSystem/
└── src/
    ├── model/
    │   ├── Participant.java
    │   ├── Problem.java        ← Immutable class
    │   └── Submission.java
    ├── service/
    │   ├── ContestManager.java       ← Interface
    │   └── ContestManagerImpl.java   ← Implementation
    ├── util/
    │   └── ValidationUtil.java
    └── Main.java               ← Driver class
```

## How to Compile & Run

### Step 1 — Compile all files
```
cd src
javac -d . model/*.java service/*.java util/*.java Main.java
```

### Step 2 — Run
```
java Main
```

## Sample Input
```
3
1 TwoSum Easy 100
2 BinaryTree Medium 200
3 DynamicProg Hard 300
4
1 Alice
2 bob
3 CHARLIE
4 diana
6
1 1 1 Accepted
2 2 1 Accepted
3 3 1 Accepted
4 1 2 Accepted
5 2 2 Rejected
6 3 3 Accepted
```

## Rubric Coverage
| Item                        | Location                        |
|-----------------------------|---------------------------------|
| Separate driver class       | Main.java                       |
| equals() + hashCode()       | All 3 model classes             |
| Immutable class             | Problem.java                    |
| Interface + Generics        | ContestManager.java             |
| Comparable (built-in iface) | Participant.java                |
| HashMap, TreeSet, List, Set | ContestManagerImpl.java         |
| Stream API                  | getTop3, filter, count, average |
