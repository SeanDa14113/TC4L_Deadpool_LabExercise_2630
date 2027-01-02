package data;

import controller.ApplicationController;
import controller.PlacementController;
import controller.ReportController;
import model.AcademicSupervisor;
import model.Application;
import model.Company;
import model.CompanySupervisor;
import model.Coordinator;
import model.Opportunity;
import model.Placement;
import model.ReportStatus;
import model.Student;
import model.WeeklyReport;

// Sample records for the demo, kept in memory and loaded when the app starts
public class SampleData {
    public static void load() {
        DataStore store = DataStore.getInstance();
        store.clear();
        Student ali = new Student("S1", "Ali");
        Student mei = new Student("S2", "Mei Ling (placement approved)");
        store.addUser(ali);
        store.addUser(mei);
        Student siva = new Student("S3", "Siva (placement approved)");
        Student farah = new Student("S4", "Farah (two applications)");
        store.addUser(siva);
        store.addUser(farah);

        Company acme = new Company("C1", "Acme Tech");
        Company nova = new Company("C2", "Nova Systems");
        store.addCompany(acme);
        store.addCompany(nova);

        // Added after the companies because each company supervisor belongs to one
        store.addUser(new AcademicSupervisor("U1", "Dr Lim (academic supervisor)"));
        store.addUser(new CompanySupervisor("U2", "Mr Kumar (Acme Tech supervisor)", acme));
        store.addUser(new CompanySupervisor("U3", "Ms Tan (Nova Systems supervisor)", nova));
        store.addUser(new Coordinator("U4", "Puan Siti (coordinator)"));
        store.addUser(new AcademicSupervisor("U5", "Dr Wong (academic supervisor)"));

        Opportunity dev = new Opportunity("O1", acme, "Software Developer Intern", 2);
        store.addOpportunity(dev);
        Opportunity qa = new Opportunity("O2", acme, "QA Intern", 1);
        Opportunity analyst = new Opportunity("O3", nova, "Data Analyst Intern", 3);
        store.addOpportunity(qa);
        store.addOpportunity(analyst);

        // Lets you try weekly reports before the coordinator screens exist
        ApplicationController applications = new ApplicationController();
        Application approved = applications.apply(mei, dev);
        approved.approve();
        Placement placement = new Placement("P1", approved);
        store.addPlacement(placement);

        // Siva takes the only QA place, so approving Farah for QA is refused.
        // Approving Farah for Data Analyst works and cancels the QA application.
        new PlacementController().approve(applications.apply(siva, qa));
        applications.apply(farah, qa);
        applications.apply(farah, analyst);

        // Mei Ling can revise week 1 because it was sent back
        WeeklyReport week1 = new ReportController().submitReport(mei, placement, 1,
            "Set up my computer and joined the team meeting.", null);
        week1.review(ReportStatus.REVISION_REQUIRED, "Please describe the tasks you did each day.");
    }
}
