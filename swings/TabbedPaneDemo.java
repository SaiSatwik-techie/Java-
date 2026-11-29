import javax.swing.*;
import java.awt.*;

public class TabbedPaneDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JTabbedPane Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);

            JPanel home = new JPanel();
            home.add(new JLabel("Welcome to the Home tab"));

            JPanel profile = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
            profile.add(new JLabel("Name:"));
            profile.add(new JTextField(14));

            JPanel settings = new JPanel(new GridLayout(0, 1));
            settings.add(new JCheckBox("Enable notifications", true));
            settings.add(new JCheckBox("Dark mode"));

            tabs.addTab("Home", home);
            tabs.addTab("Profile", null, profile, "Edit your profile");   // icon = null, with tooltip
            tabs.addTab("Settings", settings);
            tabs.setSelectedIndex(1);                                     // open Profile first

            JLabel status = new JLabel("Current tab: Profile");
            tabs.addChangeListener(e ->
                status.setText("Current tab: " + tabs.getTitleAt(tabs.getSelectedIndex())));

            frame.add(tabs, BorderLayout.CENTER);
            frame.add(status, BorderLayout.SOUTH);
            frame.setSize(380, 200);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
