import java.util.*;

public class CharacterController {
    private CharacterView view;
    private List<GameCharacter> characters = new ArrayList<>();
    private CharacterMemento backup;

    public CharacterController(CharacterView view) {
        this.view = view;

        view.btnGen.addActionListener(e -> {
            String name = view.nameField.getText();
            RaceAbstractFactory rf = view.raceCombo.getSelectedIndex() == 0 ? new HighElfFactory() : new HillDwarfFactory();
            GameCharacter c = new GameCharacter(name, rf, (String)view.classCombo.getSelectedItem());
            characters.add(c);
            log("Created: " + c.getName() + " (HP: " + c.getFinalHp() + ")");
        });

        view.btnSave.addActionListener(e -> {
            if (!characters.isEmpty()) {
                backup = characters.get(characters.size() - 1).save();
                log("State Saved for " + characters.get(characters.size() - 1).getName());
            }
        });

        view.btnUndo.addActionListener(e -> {
            if (backup != null && !characters.isEmpty()) {
                characters.get(characters.size() - 1).restore(backup);
                log("State Restored!");
            }
        });

        view.btnExport.addActionListener(e -> {
            for (GameCharacter c : characters) {
                ElementVisitor v = new ElementVisitor(c.getName() + ".json");
                c.accept(v);
                v.saveToJsonFile();
            }
            log("Exported " + characters.size() + " characters to JSON.");
        });
    }

    private void log(String msg) { view.logArea.append(msg + "\n"); }
}