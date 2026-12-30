package model;

public class RejectedState implements ApplicationState {
    public void approve(Application a) { refuse(); }
    public void reject(Application a) { refuse(); }
    public void cancel(Application a) { refuse(); }
    public String getStatus() { return "Rejected"; }

    private void refuse() {
        throw new IllegalStateException("Only a Pending application can be changed.");
    }
}
