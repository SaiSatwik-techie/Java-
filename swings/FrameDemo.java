import javax.swing.*;
import java.awt.*;

public class FrameDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JFrame Demo - BorderLayout");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(440, 240);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(8, 8));            // default is already BorderLayout
            frame.getContentPane().setBackground(new Color(0xE8F4F8));

            frame.add(new JLabel("NORTH region", SwingConstants.CENTER), BorderLayout.NORTH);
            frame.add(new JButton("WEST"),  BorderLayout.WEST);
            frame.add(new JButton("EAST"),  BorderLayout.EAST);
            frame.add(new JButton("SOUTH"), BorderLayout.SOUTH);
            frame.add(new JLabel("CENTER region", SwingConstants.CENTER), BorderLayout.CENTER);

            frame.setVisible(true);
        });
    }
}
