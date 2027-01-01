package model;

public class AcademicSupervisor extends User {

    public AcademicSupervisor(String id, String name) {
        super(id, name);
    }

    @Override
    public String getDashboardName() {
        return "AcademicSupervisorDashboard";
    }
}
