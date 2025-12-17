import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.util.TreeMap;

public class ElementVisitor implements DataElementsVisitor {
    private JSONObject characterJson;
    private String fileName;

    public ElementVisitor(String fileName) { this.fileName = fileName; }

    public void visit(GameCharacter character) {
        characterJson = new JSONObject();
        characterJson.put("Name", character.getName());
        characterJson.put("FinalHP", character.getFinalHp());
    }

    public void visit(Stats stats) {
        characterJson.put("Attributes", new TreeMap<>(stats.getMap())); // [cite: 60, 61]
    }

    public void visit(CharacterClass charClass) {
        JSONObject c = new JSONObject();
        c.put("ClassName", charClass.getName());
        characterJson.put("Class", c);
    }

    public void visit(CharacterRace charRace) {
        JSONObject r = new JSONObject();
        r.put("RaceName", charRace.getName());
        characterJson.put("Race", r);
    }

    public void saveToJsonFile() {
        try (FileWriter file = new FileWriter(fileName)) {
            file.write(characterJson.toJSONString()); // [cite: 66]
        } catch (Exception e) { e.printStackTrace(); }
    }
}