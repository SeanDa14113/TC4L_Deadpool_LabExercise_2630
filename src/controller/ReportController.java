package controller;

import data.DataStore;
import model.Placement;
import model.ReportStatus;
import model.Student;
import model.WeeklyReport;
import java.util.ArrayList;
import java.util.List;

// Student methods only. Jack adds the supervisor methods to this file.
public class ReportController {
    private final DataStore store = DataStore.getInstance();

    public List<Placement> listStudentPlacements(Student student) {
        List<Placement> result = new ArrayList<>();
        for (Placement p : store.getPlacements()) {
            if (p.isApproved() && p.getApplication().getStudent() == student) {
                result.add(p);
            }
        }
        return result;
    }

    public List<WeeklyReport> listStudentReports(Student student, Placement p) {
        requireOwner(student, p);
        return new ArrayList<>(p.getReports());
    }

    public WeeklyReport submitReport(Student student, Placement p, int week,
                                     String summary, WeeklyReport revisionOf) {
        requireOwner(student, p);
        if (summary == null || summary.trim().isEmpty()) {
            throw new IllegalArgumentException("Please write an activity summary.");
        }
        validateWeek(p, week, revisionOf);
        WeeklyReport report = new WeeklyReport(week, summary.trim(), revisionOf);
        p.addReport(report);
        return report;
    }

    private void requireOwner(Student student, Placement p) {
        if (p == null || !p.isApproved() || p.getApplication().getStudent() != student) {
            throw new IllegalStateException("You need your own approved placement.");
        }
    }

    private void validateWeek(Placement p, int week, WeeklyReport revisionOf) {
        if (week < 1) {
            throw new IllegalArgumentException("Week must be 1 or more.");
        }
        WeeklyReport latest = null;
        for (WeeklyReport r : p.getReports()) {
            if (r.getWeekNumber() == week) latest = r;
        }
        if (latest == null) {
            if (revisionOf != null) {
                throw new IllegalArgumentException("There is no report for that week to revise.");
            }
        } else if (latest != revisionOf || latest.getStatus() != ReportStatus.REVISION_REQUIRED) {
            throw new IllegalStateException(
                "That week is already submitted. Only a report marked Revision Required can be revised.");
        }
    }
}
