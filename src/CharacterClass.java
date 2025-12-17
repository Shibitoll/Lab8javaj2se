public abstract class CharacterClass implements DataElement {
    protected String name; protected int hp;
    public abstract void printMagika();
    public int getBaseHP() { return hp; }
    public String getName() { return name; }
    public void accept(DataElementsVisitor v) { v.visit(this); }
}