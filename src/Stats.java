import java.util.*;

public class Stats implements DataElement {
    private Map<String, Integer> stats; // [cite: 104]
    public static final String[] ATTR_NAMES = {"STR", "DEX", "CON", "INT", "WIS", "CHA"}; // [cite: 105]
    private static final Random random = new Random(); // [cite: 106]

    public Stats() {
        this.stats = new TreeMap<>(); // [cite: 107]
        for (String attr : ATTR_NAMES) stats.put(attr, 0); // [cite: 108]
    }

    public static Stats generate() {
        Stats s = new Stats();
        for (String attr : ATTR_NAMES) s.stats.put(attr, random.nextInt(16) + 3); // [cite: 110]
        return s;
    }

    public void addBonuses(Stats bonuses) {
        for (String attr : ATTR_NAMES) {
            this.stats.put(attr, this.stats.get(attr) + bonuses.get(attr)); // [cite: 112]
        }
    }

    public int get(String key) { return stats.getOrDefault(key, 0); } // [cite: 113]
    public Map<String, Integer> getMap() { return stats; } // [cite: 115]

    @Override
    public void accept(DataElementsVisitor visitor) { visitor.visit(this); } // [cite: 117]
}