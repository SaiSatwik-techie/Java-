import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class IconLabelDemo {
    // A custom Icon: any class implementing javax.swing.Icon can be shown in a label
    static class CircleIcon implements Icon {
        private final Color color; private final int size;
        CircleIcon(Color color, int size) { this.color = color; this.size = size; }
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillOval(x, y, size, size);
            g2.dispose();
        }
        public int getIconWidth()  { return size; }
        public int getIconHeight() { return size; }
    }

    // ImageIcon built from an in-memory image (new ImageIcon("logo.png") loads a file)
    static ImageIcon makeImageIcon() {
        BufferedImage img = new BufferedImage(48, 48, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(new Color(0x13A89E)); g.fillRect(0, 0, 48, 48);
        g.setColor(Color.WHITE);         g.fillOval(10, 10, 28, 28);
        g.dispose();
        return new ImageIcon(img);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Icons and Labels");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
            panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

            panel.add(new JLabel("1. Plain text label"));
            panel.add(new JLabel(new CircleIcon(new Color(0x13A89E), 28)));
            panel.add(new JLabel("3. Text with icon",
                    new CircleIcon(new Color(0x0B2545), 22), SwingConstants.LEFT));

            JLabel below = new JLabel("4. Text below icon", makeImageIcon(), SwingConstants.CENTER);
            below.setVerticalTextPosition(SwingConstants.BOTTOM);
            below.setHorizontalTextPosition(SwingConstants.CENTER);
            panel.add(below);

            JLabel styled = new JLabel("5. Styled label");
            styled.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 18));
            styled.setForeground(new Color(0x0B2545));
            styled.setToolTipText("Hover text");
            panel.add(styled);

            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
