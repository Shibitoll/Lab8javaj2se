public class HighElf extends CharacterRace {
    public HighElf() { this.name = "High Elf"; bonuses.getMap().put("DEX", 2); bonuses.getMap().put("INT", 1); } // [cite: 88, 89]
    public void saySMTH() { System.out.println("Magic flows..."); }
}