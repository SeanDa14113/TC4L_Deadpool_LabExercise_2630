package model;

import java.util.ArrayList;
import java.util.List;

// TEMPORARY: Ian's class (only what the student side needs)
public class Placement {
    private final String id;
    private final Application application;
    private final List<WeeklyReport> reports = new ArrayList<>();

    public Placement(String id, Application application) {
        this.id = id;
        this.application = application;
    }

    public String getId() { return id; }
    public Application getApplication() { return application; }
    public boolean isApproved() { return application.getStatus().equals("Approved"); }
    public List<WeeklyReport> getReports() { return reports; }
    public void addReport(WeeklyReport r) { reports.add(r); }
}
