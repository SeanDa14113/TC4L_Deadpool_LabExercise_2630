package test;

import controller.*;
import model.*;
import data.DataStore;

// Run only in an isolated test process. Each case resets the in-memory store.
public class ApprovalTests {
    private static final DataStore db = DataStore.getInstance();
    private static final PlacementController controller = new PlacementController();
    private static Application first, second, rejected, other;

    public static void main(String[] args) { run(); }

    public static void run() {
        try {
            testSuccessfulApproval();
            testCapacityRejection();
            testSecondApprovedPlacement();
        } finally {
            db.clear();
        }
    }

    private static void reset() {
        db.clear();
        Student s = new Student("S1","Alex"), t = new Student("S2","Jo");
        db.addUser(s);
        db.addUser(t);
        OpportunityController jobs = new OpportunityController();
        Company c = jobs.createCompany("C1","Example");
        Opportunity one = jobs.createOpportunity("O1",c,"Analyst",1);
        Opportunity two = jobs.createOpportunity("O2",c,"Developer",2);
        Opportunity three = jobs.createOpportunity("O3",c,"Designer",1);
        first = new Application("A1",s,one);
        second = new Application("A2",s,two);
        rejected = new Application("A3",s,three);
        other = new Application("A4",t,one);
        for (Application a : new Application[]{first, second, rejected, other}) db.addApplication(a);
        controller.reject(rejected);
    }

    private static void check(boolean result) {
        if (!result) throw new AssertionError("Unexpected application or placement state");
    }

    private static void blocked(Runnable action) {
        try { action.run(); }
        catch (IllegalStateException expected) { return; }
        throw new AssertionError("Expected refusal");
    }

    private static void testSuccessfulApproval() {
        reset();
        Placement p = controller.approve(first);
        check(p.isApproved() && p.getApplication()==first && db.getPlacements().size()==1);
        check("Cancelled".equalsIgnoreCase(second.getStatus()) && "Cancelled".equalsIgnoreCase(rejected.getStatus()));
        check("Pending".equalsIgnoreCase(other.getStatus()));
        blocked(() -> controller.reject(first));
        blocked(() -> controller.approve(second));
        System.out.println("PASS approval, cancellation, status guards");
    }

    private static void testCapacityRejection() {
        reset();
        controller.approve(first);
        blocked(() -> controller.approve(other));
        check(db.getPlacements().size()==1 && "Pending".equalsIgnoreCase(other.getStatus()));
        System.out.println("PASS full capacity preserves pending status");
    }

    private static void testSecondApprovedPlacement() {
        reset();
        controller.approve(first);
        // Simulate a stale request that bypassed the student screen.
        Application late = new Application("A5",first.getStudent(),second.getOpportunity());
        db.addApplication(late);
        blocked(() -> controller.approve(late));
        check(db.getPlacements().size()==1 && "Pending".equalsIgnoreCase(late.getStatus()));
        System.out.println("PASS second placement blocked despite free slots");
    }
}
