// Inheritance: Lawyer extends Person and reuses Person's fields via super
public class Lawyer extends Person {
    // Encapsulation: role is private, accessed via getter
    private String role;

    public Lawyer(int id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void assignToCase(Case c) {
        c.assignLawyer(this);
    }
}
