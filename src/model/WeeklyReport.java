package model;

// TEMPORARY: Jack's class
public class WeeklyReport {
    private final int weekNumber;
    private final String activitySummary;
    private final WeeklyReport revisionOf;
    private ReportStatus status = ReportStatus.PENDING;
    private String feedback = "";

    public WeeklyReport(int weekNumber, String activitySummary, WeeklyReport revisionOf) {
        this.weekNumber = weekNumber;
        this.activitySummary = activitySummary;
        this.revisionOf = revisionOf;
    }

    public int getWeekNumber() { return weekNumber; }
    public String getActivitySummary() { return activitySummary; }
    public ReportStatus getStatus() { return status; }
    public String getFeedback() { return feedback; }
    public WeeklyReport getRevisionOf() { return revisionOf; }

    public void review(ReportStatus status, String feedback) {
        this.status = status;
        this.feedback = feedback;
    }
}
