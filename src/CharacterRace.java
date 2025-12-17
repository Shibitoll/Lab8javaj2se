public abstract class CharacterRace implements DataElement {
    protected String name; protected Stats bonuses = new Stats();
    public String getName() { return name; }
    public Stats getRaceBonuses() { return bonuses; }
    public abstract void saySMTH();
    public void accept(DataElementsVisitor v) { v.visit(this); }
}