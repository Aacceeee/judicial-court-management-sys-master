// Inheritance: Judge is a derived class of Person (use super in constructor)
public class Judge extends Person {
    public Judge(int id, String name) {
        super(id, name);
    }

    public void assignCase(Case c) {
        c.assignJudge(this);
    }
}
