public class Eve extends Woman {
    public Eve() { super(); }

    @Override
    protected void validate() {
        super.validate();
        if (!getParents().isEmpty()) fail("eve_has_no_parents");
        if (getSpouse() == null || getSpouse().getClass() != Adam.class) fail("eve_married_to_adam");
    }
}
