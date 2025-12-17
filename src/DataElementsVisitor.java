public interface DataElementsVisitor {
    void visit(GameCharacter character); // [cite: 52]
    void visit(Stats stats); // [cite: 52]
    void visit(CharacterClass charClass); // [cite: 52]
    void visit(CharacterRace charRace); // [cite: 52]
}