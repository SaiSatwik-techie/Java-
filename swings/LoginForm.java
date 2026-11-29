import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LoginForm {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Login");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextField user = new JTextField(12);
            JPasswordField pass = new JPasswordField(12);
            JButton login = new JButton("Login");

            login.addActionListener(e -> {
                char[] entered = pass.getPassword();
                boolean ok = user.getText().equals("admin")
                          && Arrays.equals(entered, "swing123".toCharArray());
                Arrays.fill(entered, '0');
                if (ok) JOptionPane.showMessageDialog(frame, "Welcome, admin!", "Success",
                                                      JOptionPane.INFORMATION_MESSAGE);
                else    JOptionPane.showMessageDialog(frame, "Invalid username or password",
                                                      "Error", JOptionPane.ERROR_MESSAGE);
            });

            JPanel p = new JPanel(new GridLayout(3, 2, 8, 8));
            p.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
            p.add(new JLabel("Username:")); p.add(user);
            p.add(new JLabel("Password:")); p.add(pass);
            p.add(new JLabel());            p.add(login);

            frame.add(p);
            frame.getRootPane().setDefaultButton(login);        // Enter key presses Login
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
