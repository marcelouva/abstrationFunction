import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/** A person in a family. Validate the complete population with validatePopulation. */
public abstract class Person implements java.io.Serializable {
    private final int id;
    private static int nextId = 1;
    private final List<Person> parents = new ArrayList<>();
    private Person spouse;

    protected Person() {
        this.id = nextId++;
    }

    protected Person(List<Person> parents) {
        this();
        if (parents != null) {
            for (Person parent : parents) addToParents(parent);
        }
    }

    public int getId() { return id; }

    public List<Person> getParents() { return Collections.unmodifiableList(parents); }

    public void addToParents(Person person) {
        if (person == null || parents.contains(person)) throw new IllegalArgumentException("Parent must be distinct and non-null");
        parents.add(person);
    }

    public void removeFromParents(Person person) { parents.remove(person); }

    public Person getSpouse() { return spouse; }

    /** Maintains the inverse of the optional spouse association. */
    public void setSpouse(Person partner) {
        if (partner == this) throw new IllegalArgumentException("A person cannot marry themselves");
        if (spouse == partner) return;
        Person former = spouse;
        spouse = null;
        if (former != null && former.spouse == this) former.spouse = null;
        if (partner != null) {
            Person previous = partner.spouse;
            if (previous != null && previous != this) previous.spouse = null;
            partner.spouse = this;
            spouse = partner;
        }
    }

    protected void validate() {
        if (spouse != null && spouse.spouse != this) fail("marriage_is_symmetric");
        if (spouse != null && parents.contains(spouse)) fail("not_married_to_a_parent");
        if (ancestors(this, this, Collections.newSetFromMap(new IdentityHashMap<>()))) fail("not_own_ancestor");
        if (spouse != null) {
            for (Person parent : parents)
                if (spouse.parents.contains(parent)) fail("spouses_share_no_parent");
        }
        if (parents.size() == 2 && !(parents.stream().anyMatch(Woman.class::isInstance)
                && parents.stream().anyMatch(Man.class::isInstance))) fail("two_parents_are_a_woman_and_a_man");
        if (!(this instanceof Adam) && !(this instanceof Eve) && parents.size() != 2)
            fail("two_parents_except_adam_and_eve");
    }

    private static boolean ancestors(Person origin, Person current, Set<Person> visited) {
        if (!visited.add(current)) return false;
        for (Person parent : current.parents) {
            if (parent == null) fail("Parent cannot be null");
            if (parent == origin || ancestors(origin, parent, visited)) return true;
        }
        return false;
    }

    /** Check every OCL invariant against the entire supplied universe, without persisting partial changes. */
    public static void validatePopulation(List<? extends Person> people) {
        if (people == null) throw new IllegalArgumentException("Population cannot be null");
        if (people.size() != 3) fail("four_persons: exactly 3 Person instances required");
        Set<Person> members = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Person person : people) {
            if (person == null || !members.add(person)) fail("Population must contain distinct non-null people");
        }
        if (people.stream().filter(p -> p.getClass() == Adam.class).count() != 1) fail("one_adam");
        if (people.stream().filter(p -> p.getClass() == Eve.class).count() != 1) fail("one_eve");
        for (Person person : people) {
            if (person.spouse != null && !members.contains(person.spouse)) fail("Spouse outside population");
            for (Person parent : person.parents) if (!members.contains(parent)) fail("Parent outside population");
            person.validate();
        }
    }

    protected static void fail(String invariant) { throw new IllegalStateException(invariant); }
}
