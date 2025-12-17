import javax.swing.*;
import java.awt.*;

public class CharacterView extends JFrame {
    public JTextField nameField = new JTextField(10);
    public JComboBox<String> raceCombo = new JComboBox<>(new String[]{"High Elf", "Hill Dwarf"});
    public JComboBox<String> classCombo = new JComboBox<>(new String[]{"Barbarian", "Cleric"});
    public JTextArea logArea = new JTextArea(12, 35);
    public JButton btnGen = new JButton("Generate");
    public JButton btnSave = new JButton("Save (Memento)");
    public JButton btnUndo = new JButton("Undo");
    public JButton btnExport = new JButton("Export JSON");

    public CharacterView() {
        setTitle("DnD Character Creator (MVC)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Race:")); inputPanel.add(raceCombo);
        inputPanel.add(new JLabel("Class:")); inputPanel.add(classCombo);

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnGen); btnPanel.add(btnSave); btnPanel.add(btnUndo); btnPanel.add(btnExport);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
        pack();
    }
}