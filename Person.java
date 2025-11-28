// Inheritance: This is the base (parent) class for people in the system.
// Judge and Lawyer extend this class using extends Person.
public abstract class Person {
    // Encapsulation: keep fields private and access via getters/setters
    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

