import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

/** Atomic mutations of a complete, OCL-valid population. */
public final class Family implements java.io.Serializable {
    private final List<Person> people;

    public Family(List<? extends Person> members) {
        Person.validatePopulation(members);
        people = Collections.unmodifiableList(new ArrayList<>(members));
    }

    public List<Person> getPeople() { return people; }

    /** Apply a relationship edit; restore both associations if validation fails. */
    public void change(Consumer<Family> edit) {
        List<List<Person>> parents = new ArrayList<>();
        List<Person> spouses = new ArrayList<>();
        for (Person person : people) {
            parents.add(new ArrayList<>(person.getParents()));
            spouses.add(person.getSpouse());
        }
        try {
            edit.accept(this);
            Person.validatePopulation(people);
        } catch (RuntimeException ex) {
            for (Person person : people) person.setSpouse(null);
            for (Person person : people) {
                for (Person parent : new ArrayList<>(person.getParents())) person.removeFromParents(parent);
            }
            for (int i = 0; i < people.size(); i++) {
                for (Person parent : parents.get(i)) people.get(i).addToParents(parent);
            }
            for (int i = 0; i < people.size(); i++) {
                if (spouses.get(i) != null) people.get(i).setSpouse(spouses.get(i));
            }
            throw ex;
        }
    }
}
