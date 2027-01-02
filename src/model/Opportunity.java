package model;

public class Opportunity {
    private final String id;
    private Company company;
    private String position;
    private int capacity;

    public Opportunity(String id, Company company, String position, int capacity) {
        checkCapacity(capacity);
        this.id = id;
        this.company = company;
        this.position = position;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public Company getCompany() { return company; }
    public String getPosition() { return position; }
    public int getCapacity() { return capacity; }

    public void update(Company company, String position, int capacity) {
        checkCapacity(capacity);
        this.company = company;
        this.position = position;
        this.capacity = capacity;
    }

    // Checked before anything is saved, so a refused change leaves the data as it was
    private static void checkCapacity(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1.");
        }
    }
}
