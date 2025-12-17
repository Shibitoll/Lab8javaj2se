import java.util.*;

public class GameCharacter implements DataElement {
    private String name; // [cite: 71]
    private CharacterRace race; // [cite: 71]
    private CharacterClass chClass; // [cite: 71]
    private Stats attributes; // [cite: 72]
    private int finalHp; // [cite: 72]

    public GameCharacter(String name, RaceAbstractFactory raceFactory, String className) {
        this.name = name; // [cite: 73]
        this.attributes = Stats.generate(); // [cite: 74]
        this.race = raceFactory.create(); // [cite: 74]
        this.chClass = className.equalsIgnoreCase("Barbarian") ? new Barbarian() : new Cleric(); // [cite: 74, 75]
        this.attributes.addBonuses(this.race.getRaceBonuses()); // [cite: 76]
        calculateHP(); // [cite: 77]
    }

    private void calculateHP() {
        int conModifier = (int) (Math.floor(attributes.get("CON") / 2.0) - 5); // [cite: 80]
        this.finalHp = Math.max(1, chClass.getBaseHP() + conModifier); // [cite: 80, 81]
    }

    public CharacterMemento save() { return new CharacterMemento(attributes.getMap(), finalHp); }
    public void restore(CharacterMemento m) {
        this.attributes.getMap().putAll(m.getStats());
        this.finalHp = m.getHp();
    }

    public String getName() { return name; } // [cite: 81]
    public int getFinalHp() { return finalHp; } // [cite: 82]

    @Override
    public void accept(DataElementsVisitor visitor) {
        visitor.visit(this); // [cite: 83]
        race.accept(visitor); // [cite: 84]
        chClass.accept(visitor); // [cite: 84]
        attributes.accept(visitor); // [cite: 84]
    }
}