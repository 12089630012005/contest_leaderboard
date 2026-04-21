===== Coding Contest & Leaderboard System =====

Project Structure:
  ContestSystem/
  ├── model/
  │   ├── Participant.java     — Mutable, implements Comparable
  │   ├── Problem.java         — IMMUTABLE (final class, private final fields)
  │   └── Submission.java      — Immutable submission record
  ├── service/
  │   ├── ContestManager.java  — Interface with Generics
  │   └── ContestManagerImpl.java — Implementation using JCF + Stream API
  ├── util/
  │   └── ValidationUtil.java  — Reusable validation helpers
  ├── Main.java                — Driver/Client class
  └── README.txt

How to Compile & Run:
  javac -d out model/*.java util/*.java service/*.java Main.java
  java -cp out Main

Sample Input:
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

Collections Used:
  HashMap<Integer, Participant>  — O(1) participant lookup
  HashMap<Integer, Problem>      — O(1) problem lookup
  TreeSet<Participant>           — auto-sorted leaderboard (Comparable)
  List<Submission>               — ordered submission log
  HashSet<String>                — unique username check O(1)

Stream API Used:
  - getTop3()                    — limit(3)
  - getParticipantsWithMoreThan  — filter + collect
  - getProblemsByDifficulty      — filter + collect
  - getTotalAcceptedSubmissions  — filter + count
  - getAverageScore              — mapToInt + average
