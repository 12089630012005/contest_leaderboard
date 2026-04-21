import model.Participant;
import model.Problem;
import model.Submission;
import service.ContestManagerImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContestManagerImpl manager = new ContestManagerImpl();

        try {
            // ── Add Problems ──────────────────────────────────────────
            System.out.println("Enter number of problems:");
            int np = sc.nextInt();
            for (int i = 0; i < np; i++) {
                int pid      = sc.nextInt();
                String title = sc.next();
                String diff  = sc.next();
                int points   = sc.nextInt();
                manager.addProblem(pid, title, diff, points);
            }

            // ── Register Participants ─────────────────────────────────
            System.out.println("Enter number of participants:");
            int npart = sc.nextInt();
            for (int i = 0; i < npart; i++) {
                int id      = sc.nextInt();
                String name = sc.next();
                manager.registerParticipant(id, name);
            }

            // ── Submit Solutions ──────────────────────────────────────
            System.out.println("Enter number of submissions:");
            int nsub = sc.nextInt();
            for (int i = 0; i < nsub; i++) {
                int subId  = sc.nextInt();
                int partId = sc.nextInt();
                int probId = sc.nextInt();
                String stat = sc.next();
                manager.submitSolution(subId, partId, probId, stat);
            }

            // ── Leaderboard ───────────────────────────────────────────
            System.out.println("\n===== LEADERBOARD =====");
            int rank = 1;
            for (Participant p : manager.getLeaderboard())
                System.out.println("Rank " + rank++ + ": " + p);

            // ── Top 3 ─────────────────────────────────────────────────
            System.out.println("\n===== TOP 3 =====");
            for (Participant p : manager.getTop3())
                System.out.println(p.getName() + " - Score: " + p.getScore());

            // ── Solved more than 1 ────────────────────────────────────
            System.out.println("\n===== Solved More Than 1 Problem =====");
            List<Participant> moreThan1 = manager.getParticipantsWithMoreThan(1);
            if (moreThan1.isEmpty()) System.out.println("None");
            else for (Participant p : moreThan1)
                System.out.println(p.getName() + " solved: " + p.getProblemsSolved());

            // ── Problems by Difficulty ────────────────────────────────
            System.out.println("\n===== Medium Problems =====");
            List<Problem> medProblems = manager.getProblemsByDifficulty("Medium");
            if (medProblems.isEmpty()) System.out.println("None");
            else for (Problem p : medProblems)
                System.out.println(p);

            // ── Statistics ────────────────────────────────────────────
            System.out.println("\n===== STATISTICS =====");
            System.out.println("Total Accepted Submissions : " + manager.getTotalAcceptedSubmissions());
            System.out.println("Average Score              : " + manager.getAverageScore());

            // ── Search ────────────────────────────────────────────────
            System.out.println("\n===== SEARCH =====");
            System.out.println("Participant ID 1 Present  : " + manager.isParticipantPresent(1));
            System.out.println("Participant ID 99 Present : " + manager.isParticipantPresent(99));

            // ── All Submissions ───────────────────────────────────────
            System.out.println("\n===== ALL SUBMISSIONS =====");
            for (Submission s : manager.getAllSubmissions())
                System.out.println(s);

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
