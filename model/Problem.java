package model;

import java.util.Objects;

// Immutable class — final class, private final fields, no setters
public final class Problem {
    private final int problemId;
    private final String title;
    private final String difficulty;
    private final int points;

    public Problem(int problemId, String title, String difficulty, int points) {
        if (points <= 0) throw new RuntimeException("INVALID INPUT");
        this.problemId  = problemId;
        this.title      = formatName(title);
        this.difficulty = formatName(difficulty);
        this.points     = points;
    }

    private String formatName(String s) {
        if (s == null || s.isEmpty()) throw new RuntimeException("INVALID INPUT");
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    public int getProblemId()     { return problemId; }
    public String getTitle()      { return title; }
    public String getDifficulty() { return difficulty; }
    public int getPoints()        { return points; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Problem)) return false;
        Problem p = (Problem) o;
        return this.problemId == p.problemId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(problemId);
    }

    @Override
    public String toString() {
        return "Problem{id=" + problemId + ", title=" + title +
               ", difficulty=" + difficulty + ", points=" + points + "}";
    }
}
