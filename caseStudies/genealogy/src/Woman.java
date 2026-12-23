import java.util.List;

public class Woman extends Person {
    public Woman() { super(); }
    public Woman(List<Person> parents) { super(parents); }

    @Override
    protected void validate() {
        super.validate();
        if (!(getSpouse() instanceof Man)) fail("woman_married_to_a_man");
    }
}
