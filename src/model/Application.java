package model;

public class Application {
    private final String id;
    private final Student student;
    private final Opportunity opportunity;
    private ApplicationState state = new PendingState();

    public Application(String id, Student student, Opportunity opportunity) {
        this.id = id;
        this.student = student;
        this.opportunity = opportunity;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public String getStatus() { return state.getStatus(); }

    public void approve() { state.approve(this); }
    public void reject() { state.reject(this); }
    public void cancel() { state.cancel(this); }

    void setState(ApplicationState state) { this.state = state; }
}
