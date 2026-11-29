import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemListener;

public class CheckBoxDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JCheckBox Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JCheckBox cheese   = new JCheckBox("Extra Cheese");
            JCheckBox mushroom = new JCheckBox("Mushrooms", true);   // initially selected
            JCheckBox olives   = new JCheckBox("Olives");
            JCheckBox[] boxes = { cheese, mushroom, olives };
            JLabel summary = new JLabel();

            // One listener shared by all boxes; fires on every select/deselect
            ItemListener listener = e -> {
                StringBuilder sb = new StringBuilder("Toppings:");
                for (JCheckBox box : boxes) {
                    if (box.isSelected()) sb.append(' ').append(box.getText()).append(';');
                }
                summary.setText(sb.toString());
            };
            for (JCheckBox box : boxes) box.addItemListener(listener);
            listener.itemStateChanged(null);                       // show the initial state

            JPanel panel = new JPanel(new GridLayout(0, 1));
            panel.setBorder(BorderFactory.createTitledBorder("Choose toppings"));
            for (JCheckBox box : boxes) panel.add(box);

            frame.add(panel, BorderLayout.CENTER);
            frame.add(summary, BorderLayout.SOUTH);
            frame.setSize(360, 200);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
