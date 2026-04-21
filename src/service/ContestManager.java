package service;

import model.Participant;
import model.Problem;
import model.Submission;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ContestManager {
    void registerParticipant(int id, String name);
    void addProblem(int problemId, String title, String difficulty, int points);
    void submitSolution(int submissionId, int participantId, int problemId, String status);

    Set<Participant> getLeaderboard();
    List<Participant> getTop3();

    Participant searchParticipant(int id);
    boolean isParticipantPresent(int id);

    List<Participant> getParticipantsWithMoreThan(int problemsSolved);
    List<Problem> getProblemsByDifficulty(String difficulty);

    long getTotalAcceptedSubmissions();
    double getAverageScore();
    Map<Integer, Participant> getAllParticipants();
    List<Submission> getAllSubmissions();
}
