package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Placement {
    private final String id;
    private final Application application;
    private final List<WeeklyReport> reports = new ArrayList<>();

    public Placement(String id, Application application) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Missing placement ID.");
        this.id = id.trim();
        this.application = Objects.requireNonNull(application);
        if (!isApproved()) throw new IllegalStateException("An approved application is required.");
    }

    public String getId() { return id; }
    public Application getApplication() { return application; }
    public boolean isApproved() { return "Approved".equalsIgnoreCase(application.getStatus()); }
    public List<WeeklyReport> getReports() { return List.copyOf(reports); }

    // System-only cancellation after an approval. RejectedState refuses manual cancel().
    public void cancelAlternative(Application other) {
        if (!isApproved() || other == null || other == application ||
                !other.getStudent().getId().equals(application.getStudent().getId()))
            throw new IllegalArgumentException("Expected another application from this student.");
        if ("Rejected".equals(other.getStatus())) {
            other.setState(new CancelledState());
        } else if ("Pending".equals(other.getStatus())) {
            other.cancel();
        }
    }

    public void addReport(WeeklyReport r) {
        if (!isApproved() || r == null) throw new IllegalArgumentException("An approved placement and report are required.");
        WeeklyReport latest = null;
        for (WeeklyReport previous : reports)
            if (previous.getWeekNumber() == r.getWeekNumber()) latest = previous;
        if (r.getWeekNumber() < 1 || r.getRevisionOf() != latest ||
                (latest != null && latest.getStatus() != ReportStatus.REVISION_REQUIRED))
            throw new IllegalArgumentException("Use a new week or revise its latest returned report.");
        reports.add(r);
    }
}
