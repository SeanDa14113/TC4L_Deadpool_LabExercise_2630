package controller;

import data.DataStore;
import model.Application;
import model.Opportunity;
import model.Student;
import java.util.ArrayList;
import java.util.List;

public class ApplicationController {
    private final DataStore store = DataStore.getInstance();

    public List<Opportunity> listOpportunities() {
        return new ArrayList<>(store.getOpportunities());
    }

    public Application apply(Student student, Opportunity opportunity) {
        for (Application a : store.getApplications()) {
            if (a.getStudent() == student && a.getOpportunity() == opportunity) {
                throw new IllegalStateException("You already applied for " + opportunity.getPosition() + ".");
            }
        }
        String id = "A" + (store.getApplications().size() + 1);
        Application application = new Application(id, student, opportunity);
        store.addApplication(application);
        return application;
    }

    public List<Application> viewStatus(Student student) {
        List<Application> result = new ArrayList<>();
        for (Application a : store.getApplications()) {
            if (a.getStudent() == student) result.add(a);
        }
        return result;
    }
}
