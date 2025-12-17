import java.util.*;

public class CharacterMemento {
    private final Map<String, Integer> statsState;
    private final int hpState;

    public CharacterMemento(Map<String, Integer> stats, int hp) {
        this.statsState = new TreeMap<>(stats);
        this.hpState = hp;
    }

    public Map<String, Integer> getStats() { return statsState; }
    public int getHp() { return hpState; }
}