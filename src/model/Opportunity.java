package model;

public class Opportunity {
    private final String id;
    private Company company;
    private String position;
    private int capacity;

    public Opportunity(String id, Company company, String position, int capacity) {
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
        this.company = company;
        this.position = position;
        this.capacity = capacity;
    }
}
