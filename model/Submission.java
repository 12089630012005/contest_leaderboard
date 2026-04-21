package model;

import java.util.Objects;

public class Submission {
    private final int submissionId;
    private final int participantId;
    private final int problemId;
    private final String status;
    private final long time;

    public Submission(int submissionId, int participantId,
                      int problemId, String status, long time) {
        this.submissionId  = submissionId;
        this.participantId = participantId;
        this.problemId     = problemId;
        this.status        = status;
        this.time          = time;
    }

    public int getSubmissionId()  { return submissionId; }
    public int getParticipantId() { return participantId; }
    public int getProblemId()     { return problemId; }
    public String getStatus()     { return status; }
    public long getTime()         { return time; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Submission)) return false;
        Submission s = (Submission) o;
        return this.submissionId == s.submissionId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(submissionId);
    }

    @Override
    public String toString() {
        return "Submission{id=" + submissionId +
               ", participantId=" + participantId +
               ", problemId=" + problemId +
               ", status=" + status + "}";
    }
}
