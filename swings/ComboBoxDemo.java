import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

public class ComboBoxDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JComboBox Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            String[] courses = { "Java", "Python", "C++", "Data Structures" };
            JComboBox<String> combo = new JComboBox<>(courses);
            JLabel result = new JLabel("Selected: Java (index 0)");
            JButton add = new JButton("Add 'Networks'");

            combo.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {   // ignore the DESELECTED event
                    result.setText("Selected: " + combo.getSelectedItem()
                                   + " (index " + combo.getSelectedIndex() + ")");
                }
            });
            add.addActionListener(e -> {
                combo.addItem("Networks");
                add.setEnabled(false);
            });

            JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
            top.add(new JLabel("Course:"));
            top.add(combo);
            top.add(add);

            frame.add(top, BorderLayout.CENTER);
            frame.add(result, BorderLayout.SOUTH);
            frame.setSize(400, 140);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
