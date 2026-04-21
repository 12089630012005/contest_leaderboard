package model;

import java.util.Objects;

public class Participant implements Comparable<Participant> {
    private int id;
    private String name;
    private int score;
    private int problemsSolved;

    public Participant(int id, String name) {
        this.id = id;
        this.name = formatName(name);
        this.score = 0;
        this.problemsSolved = 0;
    }

    private String formatName(String name) {
        if (name == null || name.isEmpty()) throw new RuntimeException("INVALID INPUT");
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    public void addScore(int points) {
        this.score += points;
        this.problemsSolved++;
    }

    public int getId()             { return id; }
    public String getName()        { return name; }
    public int getScore()          { return score; }
    public int getProblemsSolved() { return problemsSolved; }

    @Override
    public int compareTo(Participant other) {
        if (other.score != this.score)
            return Integer.compare(other.score, this.score);
        return this.name.compareTo(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Participant)) return false;
        Participant p = (Participant) o;
        return this.id == p.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Participant{id=" + id + ", name=" + name +
               ", score=" + score + ", solved=" + problemsSolved + "}";
    }
}
