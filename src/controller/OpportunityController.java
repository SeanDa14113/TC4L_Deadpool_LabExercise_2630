package controller;

import data.DataStore;
import model.*;
import java.util.List;

public class OpportunityController {
    private final DataStore store = DataStore.getInstance();
    public List<Company> listCompanies() { return List.copyOf(store.getCompanies()); }
    public List<Opportunity> listOpportunities() { return List.copyOf(store.getOpportunities()); }

    private String required(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Fill in every field.");
        return value.trim();
    }

    public Company createCompany(String id, String name) {
        String key = required(id);
        if (listCompanies().stream().anyMatch(c -> c.getId().equalsIgnoreCase(key)))
            throw new IllegalArgumentException("Company ID already exists.");
        Company c = new Company(key, required(name));
        store.addCompany(c);
        return c;
    }

    public void editCompany(Company c, String name) {
        if (!listCompanies().contains(c)) throw new IllegalArgumentException("Unknown company.");
        c.setName(required(name));
    }

    private void validate(Company c, int capacity) {
        if (c == null || !listCompanies().contains(c) || capacity < 1)
            throw new IllegalArgumentException("Select a company and enter at least one slot.");
    }

    public Opportunity createOpportunity(String id, Company c, String position, int capacity) {
        validate(c, capacity);
        String key = required(id);
        if (listOpportunities().stream().anyMatch(o -> o.getId().equalsIgnoreCase(key)))
            throw new IllegalArgumentException("Opportunity ID already exists.");
        Opportunity o = new Opportunity(key, c, required(position), capacity);
        store.addOpportunity(o);
        return o;
    }

    public void editOpportunity(Opportunity o, Company c, String position, int capacity) {
        validate(c, capacity);
        if (!listOpportunities().contains(o)) throw new IllegalArgumentException("Unknown opportunity.");
        long used = store.getPlacements().stream().filter(Placement::isApproved)
                .filter(p -> p.getApplication().getOpportunity().getId().equals(o.getId())).count();
        if (used > capacity || (used > 0 && !c.getId().equals(o.getCompany().getId())))
            throw new IllegalArgumentException("This change conflicts with existing placements.");
        o.update(c, required(position), capacity);
    }
}
