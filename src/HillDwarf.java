public class HillDwarf extends CharacterRace {
    public HillDwarf() { this.name = "Hill Dwarf"; bonuses.getMap().put("CON", 2); bonuses.getMap().put("WIS", 1); } // [cite: 95, 96]
    public void saySMTH() { System.out.println("Gold and stone!"); }
}