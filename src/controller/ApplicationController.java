package controller;

import data.DataStore;
import model.Application;
import model.Opportunity;
import model.Placement;
import model.Student;
import java.util.ArrayList;
import java.util.List;

public class ApplicationController {
    private final DataStore store = DataStore.getInstance();

    public List<Opportunity> listOpportunities() {
        return new ArrayList<>(store.getOpportunities());
    }

    public Application apply(Student student, Opportunity opportunity) {
        for (Placement p : store.getPlacements()) {
            if (p.isApproved() && p.getApplication().getStudent() == student) {
                throw new IllegalStateException("You already have an approved placement.");
            }
        }
        for (Application a : store.getApplications()) {
            if (a.getStudent() == student && a.getOpportunity() == opportunity) {
                throw new IllegalStateException("You already applied for " + opportunity.getPosition() + ".");
            }
        }
        Application application = new Application(nextId(), student, opportunity);
        store.addApplication(application);
        return application;
    }

    // Highest existing number plus 1, so an ID is never used twice
    private String nextId() {
        int highest = 0;
        for (Application a : store.getApplications()) {
            highest = Math.max(highest, Integer.parseInt(a.getId().substring(1)));
        }
        return "A" + (highest + 1);
    }

    public List<Application> viewStatus(Student student) {
        List<Application> result = new ArrayList<>();
        for (Application a : store.getApplications()) {
            if (a.getStudent() == student) result.add(a);
        }
        return result;
    }
}
