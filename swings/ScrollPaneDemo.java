import javax.swing.*;
import java.awt.*;

public class ScrollPaneDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JScrollPane Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextArea area = new JTextArea();                  // far taller than the window
            for (int i = 1; i <= 40; i++) {
                area.append("Line " + i + ": Swing components need a JScrollPane to scroll.\n");
            }
            area.setEditable(false);
            area.setCaretPosition(0);                          // start at the top

            JScrollPane scroll = new JScrollPane(area,         // the viewport's view
                    JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            scroll.setBorder(BorderFactory.createTitledBorder("Scrollable log"));

            frame.add(scroll, BorderLayout.CENTER);
            frame.setSize(420, 220);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
