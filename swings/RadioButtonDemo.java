import javax.swing.*;
import java.awt.*;

public class RadioButtonDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JRadioButton Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JRadioButton small  = new JRadioButton("Small");
            JRadioButton medium = new JRadioButton("Medium", true);   // default choice
            JRadioButton large  = new JRadioButton("Large");

            ButtonGroup group = new ButtonGroup();                    // makes them mutually exclusive
            group.add(small); group.add(medium); group.add(large);

            JLabel result = new JLabel("Selected size: Medium");
            java.awt.event.ActionListener listener =
                e -> result.setText("Selected size: " + e.getActionCommand());
            small.addActionListener(listener);
            medium.addActionListener(listener);
            large.addActionListener(listener);

            JPanel panel = new JPanel(new FlowLayout());
            panel.setBorder(BorderFactory.createTitledBorder("Pizza size"));
            panel.add(small); panel.add(medium); panel.add(large);

            frame.add(panel, BorderLayout.CENTER);
            frame.add(result, BorderLayout.SOUTH);
            frame.setSize(340, 150);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
