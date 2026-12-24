public class Adam extends Man {
    public Adam() { super(); }

    @Override
    protected void validate() {
        super.validate();
        if (!getParents().isEmpty()) fail("adam_has_no_parents");
        if (getSpouse() == null || getSpouse().getClass() != Eve.class) fail("adam_married_to_eve");
    }
}
