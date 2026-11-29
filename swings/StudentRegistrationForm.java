import javax.swing.*;
import java.awt.*;

public class StudentRegistrationForm {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentRegistrationForm::createGui);
    }

    private static void createGui() {
        JFrame frame = new JFrame("Student Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField name = new JTextField(14);
        JPasswordField pass = new JPasswordField(14);
        JRadioButton male = new JRadioButton("Male", true), female = new JRadioButton("Female");
        ButtonGroup gender = new ButtonGroup();
        gender.add(male); gender.add(female);
        JCheckBox coding = new JCheckBox("Coding"), music = new JCheckBox("Music"), sport = new JCheckBox("Sports");
        JComboBox<String> branch = new JComboBox<>(new String[] { "CSE", "ECE", "ME", "CE" });
        JButton register = new JButton("Register"), clear = new JButton("Clear");
        JTextArea output = new JTextArea(6, 28);
        output.setEditable(false);

        JPanel form = new JPanel(new GridLayout(5, 2, 6, 6));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 4, 10));
        form.add(new JLabel("Name:"));     form.add(name);
        form.add(new JLabel("Password:")); form.add(pass);
        JPanel g = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0)); g.add(male); g.add(female);
        form.add(new JLabel("Gender:"));   form.add(g);
        JPanel h = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0)); h.add(coding); h.add(music); h.add(sport);
        form.add(new JLabel("Hobbies:"));  form.add(h);
        form.add(new JLabel("Branch:"));   form.add(branch);

        register.addActionListener(e -> {
            StringBuilder hobbies = new StringBuilder();
            for (JCheckBox c : new JCheckBox[] { coding, music, sport })
                if (c.isSelected()) hobbies.append(c.getText()).append(' ');
            output.setText("Name   : " + name.getText()
                    + "\nGender : " + (male.isSelected() ? "Male" : "Female")
                    + "\nHobbies: " + hobbies
                    + "\nBranch : " + branch.getSelectedItem()
                    + "\nPassword length: " + pass.getPassword().length);
        });
        clear.addActionListener(e -> {
            name.setText(""); pass.setText(""); male.setSelected(true);
            coding.setSelected(false); music.setSelected(false); sport.setSelected(false);
            branch.setSelectedIndex(0); output.setText("");
        });

        JPanel buttons = new JPanel();
        buttons.add(register); buttons.add(clear);
        JPanel north = new JPanel(new BorderLayout());
        north.add(form, BorderLayout.CENTER); north.add(buttons, BorderLayout.SOUTH);

        frame.add(north, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
