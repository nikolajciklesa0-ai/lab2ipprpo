package gstu.autosalon.model;

public class Client {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private double budget;

    public Client(int id, String firstName, String lastName, String email, String phone, double budget) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.budget = budget;
    }

    public Client(String firstName, String lastName, String email, String phone, double budget) {
        this(0, firstName, lastName, email, phone, budget);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    @Override
    public String toString() {
        return String.format("%s %s (%s) - Бюджет: %.2f руб.",
                firstName, lastName, phone, budget);
    }
}