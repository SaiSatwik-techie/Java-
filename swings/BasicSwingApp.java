import javax.swing.*;
import java.awt.Font;

public class BasicSwingApp {
    public static void main(String[] args) {
        // Build the GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("My First Swing Application");
            JLabel label = new JLabel("Hello, Swing!", SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 24));
            frame.add(label);                                   // goes to the content pane
            frame.setSize(340, 160);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);                  // centre on screen
            frame.setVisible(true);
        });
    }
}
