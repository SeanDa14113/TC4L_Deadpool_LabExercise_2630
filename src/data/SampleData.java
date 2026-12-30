package data;

import controller.ApplicationController;
import model.Application;
import model.Company;
import model.Opportunity;
import model.Placement;
import model.Student;

// TEMPORARY test data. Replace with CsvLoader later.
public class SampleData {
    public static void load() {
        DataStore store = DataStore.getInstance();
        store.clear();
        Student ali = new Student("S1", "Ali");
        Student mei = new Student("S2", "Mei Ling (placement approved)");
        store.addUser(ali);
        store.addUser(mei);

        Company acme = new Company("C1", "Acme Tech");
        Company nova = new Company("C2", "Nova Systems");
        store.addCompany(acme);
        store.addCompany(nova);
        Opportunity dev = new Opportunity("O1", acme, "Software Developer Intern", 2);
        store.addOpportunity(dev);
        store.addOpportunity(new Opportunity("O2", acme, "QA Intern", 1));
        store.addOpportunity(new Opportunity("O3", nova, "Data Analyst Intern", 3));

        // Lets you try weekly reports before the coordinator screens exist
        Application approved = new ApplicationController().apply(mei, dev);
        approved.approve();
        store.addPlacement(new Placement("P1", approved));
    }
}
