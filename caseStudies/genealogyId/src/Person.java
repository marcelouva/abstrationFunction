import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 0 and 1 are reserved for Adam and Eve. */
    private static int nextId = 2;

    private final int id;
    private final List<Person> parents = new ArrayList<>();
    private Person spouse;

    protected Person() {
        this(nextId++);
    }

    protected Person(int id) {
        this.id = id;
    }

    public int getId() { return id; }

    public List<Person> getParents() { return Collections.unmodifiableList(parents); }

    public void addToParents(Person person) {
        if (person == null || parents.contains(person)) {
            throw new IllegalArgumentException("Parent must be distinct and non-null");
        }
        parents.add(person);
    }

    public void removeFromParents(Person person) { parents.remove(person); }

    public Person getSpouse() { return spouse; }

    /** Marries both people, ending any previous marriage of either; null divorces. */
    public void setSpouse(Person partner) {
        if (partner == this) {
            throw new IllegalArgumentException("A person cannot marry themselves");
        }
        if (spouse == partner) return;
        divorce();
        if (partner != null) {
            partner.divorce();
            spouse = partner;
            partner.spouse = this;
        }
    }

    private void divorce() {
        if (spouse != null) {
            spouse.spouse = null;
            spouse = null;
        }
    }
}
