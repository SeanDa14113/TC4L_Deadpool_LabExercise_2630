package data;

import model.Application;
import model.Company;
import model.Opportunity;
import model.Placement;
import model.User;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static DataStore instance;
    private final List<User> users = new ArrayList<>();
    private final List<Company> companies = new ArrayList<>();
    private final List<Opportunity> opportunities = new ArrayList<>();
    private final List<Application> applications = new ArrayList<>();
    private final List<Placement> placements = new ArrayList<>();

    private DataStore() { }

    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    public List<User> getUsers() { return users; }
    public List<Company> getCompanies() { return companies; }
    public List<Opportunity> getOpportunities() { return opportunities; }
    public List<Application> getApplications() { return applications; }
    public List<Placement> getPlacements() { return placements; }

    public void addUser(User u) { users.add(u); }
    public void addCompany(Company c) { companies.add(c); }
    public void addOpportunity(Opportunity o) { opportunities.add(o); }
    public void addApplication(Application a) { applications.add(a); }
    public void addPlacement(Placement p) { placements.add(p); }

    public void clear() {
        users.clear();
        companies.clear();
        opportunities.clear();
        applications.clear();
        placements.clear();
    }
}
