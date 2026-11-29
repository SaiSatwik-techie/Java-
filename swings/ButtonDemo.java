import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class ButtonDemo {
    private static int count = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JButton Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel display = new JLabel("Count = 0", SwingConstants.CENTER);
            display.setFont(new Font("SansSerif", Font.BOLD, 22));

            JButton inc = new JButton("Increment");
            inc.setMnemonic(KeyEvent.VK_I);                   // Alt+I
            inc.setToolTipText("Adds one to the counter");
            JButton reset = new JButton("Reset");
            JButton toggle = new JButton("Disable Increment");

            inc.addActionListener(e -> display.setText("Count = " + (++count)));
            reset.addActionListener(e -> { count = 0; display.setText("Count = 0"); });
            toggle.addActionListener(e -> {
                boolean on = !inc.isEnabled();                // flip the state
                inc.setEnabled(on);
                toggle.setText(on ? "Disable Increment" : "Enable Increment");
            });

            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            buttons.add(inc); buttons.add(reset); buttons.add(toggle);

            frame.add(display, BorderLayout.CENTER);
            frame.add(buttons, BorderLayout.SOUTH);
            frame.setSize(440, 170);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
