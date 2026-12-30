package model;

public class PendingState implements ApplicationState {
    public void approve(Application a) { a.setState(new ApprovedState()); }
    public void reject(Application a) { a.setState(new RejectedState()); }
    public void cancel(Application a) { a.setState(new CancelledState()); }
    public String getStatus() { return "Pending"; }
}
