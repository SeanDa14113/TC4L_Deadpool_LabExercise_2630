package model;

public class CompanySupervisor extends User {
    private final Company company;

    public CompanySupervisor(String id, String name, Company company) {
        super(id, name);
        this.company = company;
    }

    public Company getCompany() {
        return company;
    }

    @Override
    public String getDashboardName() {
        return "CompanySupervisorDashboard";
    }
}
