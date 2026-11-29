import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class TextFieldDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Text Fields");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextField nameField = new JTextField(15);          // 15 columns wide
            JPasswordField passField = new JPasswordField(15);  // echoes bullets, not characters
            JButton submit = new JButton("Submit");
            JLabel result = new JLabel("Enter details and press Submit");

            // Runs when the button is pressed OR Enter is pressed in the name field
            java.awt.event.ActionListener handler = e -> {
                char[] pw = passField.getPassword();           // char[] is safer than String
                result.setText("Hello, " + nameField.getText() + "! Password length = " + pw.length);
                Arrays.fill(pw, '0');                          // wipe the copy
            };
            submit.addActionListener(handler);
            nameField.addActionListener(handler);

            JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
            form.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 12));
            form.add(new JLabel("Name:"));     form.add(nameField);
            form.add(new JLabel("Password:")); form.add(passField);
            form.add(new JLabel());            form.add(submit);

            frame.add(form, BorderLayout.CENTER);
            frame.add(result, BorderLayout.SOUTH);
            ((JComponent) frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
