package model;

public interface ApplicationState {
    void approve(Application a);
    void reject(Application a);
    void cancel(Application a);
    String getStatus();
}
