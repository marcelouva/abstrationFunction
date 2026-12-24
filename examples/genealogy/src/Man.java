import java.util.List;

public class Man extends Person {
    public Man() { super(); }
    public Man(List<Person> parents) { super(parents); }

    @Override
    protected void validate() {
        super.validate();
        if (!(getSpouse() instanceof Woman)) fail("man_married_to_a_woman");
    }
}
