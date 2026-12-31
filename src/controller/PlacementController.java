package controller;

import data.DataStore;
import model.*;
import java.util.List;
import java.util.stream.Collectors;

public class PlacementController {
    private final DataStore store = DataStore.getInstance();

    public List<Application> listApplications() { return List.copyOf(store.getApplications()); }
    public List<Placement> listPlacements() { return List.copyOf(store.getPlacements()); }
    public Placement approve(Application a) {
        requirePending(a);
        if (hasApprovedPlacement(a.getStudent())) throw new IllegalStateException("Student already has a placement.");
        if (!validateCapacity(a.getOpportunity())) throw new IllegalStateException("No slots left. Application remains pending.");

        // Check all rules before changing the application state.
        int number = 1;
        List<String> ids = listPlacements().stream().map(Placement::getId).collect(Collectors.toList());
        while (ids.contains("P" + number)) number++;
        a.approve();
        Placement p = new Placement("P" + number, a);
        store.addPlacement(p);
        cancelOtherApplications(p);
        return p;
    }

    private void requirePending(Application a) {
        if (a == null || !listApplications().contains(a) || !"Pending".equalsIgnoreCase(a.getStatus()))
            throw new IllegalStateException("Select a pending application.");
    }

    public void reject(Application a) {
        requirePending(a);
        a.reject();
    }

    public boolean validateCapacity(Opportunity o) {
        return listPlacements().stream().filter(Placement::isApproved)
                .filter(p -> p.getApplication().getOpportunity().getId().equals(o.getId())).count() < o.getCapacity();
    }

    private boolean hasApprovedPlacement(Student s) {
        return listPlacements().stream().anyMatch(p -> p.isApproved() &&
                p.getApplication().getStudent().getId().equals(s.getId()));
    }

    private void cancelOtherApplications(Placement approved) {
        Application selected = approved.getApplication();
        for (Application a : listApplications()) {
            if (a != selected && a.getStudent().getId().equals(selected.getStudent().getId())
                    && !"Cancelled".equalsIgnoreCase(a.getStatus())) approved.cancelAlternative(a);
        }
    }
}
