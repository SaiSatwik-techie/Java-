import javax.swing.*;
import java.awt.*;

public class CustomComponent extends JComponent {
    private final String text;

    public CustomComponent(String text) {
        this.text = text;
        setPreferredSize(new Dimension(380, 190));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();       // work on a copy
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(new Color(0x0B2545));              // JComponent is not opaque: paint own background
        g2.fillRoundRect(8, 8, getWidth() - 16, getHeight() - 16, 28, 28);
        g2.setColor(new Color(0x13A89E));
        g2.fillOval(30, 35, 70, 70);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        g2.drawString(text, 115, 80);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(30, 140, getWidth() - 30, 140);
        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Custom JComponent");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new CustomComponent("Custom JComponent"));
            frame.pack();                              // uses preferred size
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
