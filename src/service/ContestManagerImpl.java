package service;

import model.Participant;
import model.Problem;
import model.Submission;

import java.util.*;
import java.util.stream.Collectors;

public class ContestManagerImpl implements ContestManager {

    // HashMap — O(1) lookup
    private final Map<Integer, Participant> participants = new HashMap<>();
    private final Map<Integer, Problem>     problems     = new HashMap<>();

    // List — ordered submission log
    private final List<Submission> submissions = new ArrayList<>();

    // TreeSet — auto-sorted leaderboard by score descending (uses Comparable)
    private final TreeSet<Participant> leaderboard = new TreeSet<>();

    // Set — unique username check — O(1) contains
    private final Set<String> usernames = new HashSet<>();

    // ─── Register ────────────────────────────────────────────────────────────
    @Override
    public void registerParticipant(int id, String name) {
        if (participants.containsKey(id))
            throw new RuntimeException("INVALID INPUT: Duplicate participant id");
        String formatted = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        if (usernames.contains(formatted))
            throw new RuntimeException("INVALID INPUT: Username already taken");

        Participant p = new Participant(id, name);
        participants.put(id, p);
        usernames.add(p.getName());
        leaderboard.add(p);
    }

    @Override
    public void addProblem(int problemId, String title, String difficulty, int points) {
        if (problems.containsKey(problemId))
            throw new RuntimeException("INVALID INPUT: Duplicate problem id");
        problems.put(problemId, new Problem(problemId, title, difficulty, points));
    }

    // ─── Submit ──────────────────────────────────────────────────────────────
    @Override
    public void submitSolution(int submissionId, int participantId,
                                int problemId, String status) {
        if (!participants.containsKey(participantId))
            throw new RuntimeException("INVALID INPUT: Participant not found");
        if (!problems.containsKey(problemId))
            throw new RuntimeException("INVALID INPUT: Problem not found");

        Submission sub = new Submission(submissionId, participantId,
                                        problemId, status,
                                        System.currentTimeMillis());
        submissions.add(sub);

        // If accepted → remove from TreeSet, update score, re-insert
        if (status.equalsIgnoreCase("Accepted")) {
            Participant p = participants.get(participantId);
            leaderboard.remove(p);
            p.addScore(problems.get(problemId).getPoints());
            leaderboard.add(p);
        }
    }

    // ─── Leaderboard ─────────────────────────────────────────────────────────
    @Override
    public Set<Participant> getLeaderboard() {
        return Collections.unmodifiableSet(leaderboard);
    }

    // Stream API — top 3
    @Override
    public List<Participant> getTop3() {
        return leaderboard.stream()
                .limit(3)
                .collect(Collectors.toList());
    }

    // ─── Search ──────────────────────────────────────────────────────────────
    @Override
    public Participant searchParticipant(int id) {
        if (!participants.containsKey(id))
            throw new RuntimeException("INVALID INPUT: Participant not found");
        return participants.get(id);
    }

    @Override
    public boolean isParticipantPresent(int id) {
        return participants.containsKey(id);
    }

    // ─── Stream API Filters ──────────────────────────────────────────────────
    @Override
    public List<Participant> getParticipantsWithMoreThan(int problemsSolved) {
        return participants.values().stream()
                .filter(p -> p.getProblemsSolved() > problemsSolved)
                .collect(Collectors.toList());
    }

    @Override
    public List<Problem> getProblemsByDifficulty(String difficulty) {
        String fmt = difficulty.substring(0, 1).toUpperCase() +
                     difficulty.substring(1).toLowerCase();
        return problems.values().stream()
                .filter(p -> p.getDifficulty().equals(fmt))
                .collect(Collectors.toList());
    }

    // ─── Statistics ──────────────────────────────────────────────────────────
    @Override
    public long getTotalAcceptedSubmissions() {
        return submissions.stream()
                .filter(s -> s.getStatus().equalsIgnoreCase("Accepted"))
                .count();
    }

    @Override
    public double getAverageScore() {
        return participants.values().stream()
                .mapToInt(Participant::getScore)
                .average()
                .orElse(0.0);
    }

    @Override
    public Map<Integer, Participant> getAllParticipants() {
        return Collections.unmodifiableMap(participants);
    }

    @Override
    public List<Submission> getAllSubmissions() {
        return Collections.unmodifiableList(submissions);
    }
}
