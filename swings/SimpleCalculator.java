import javax.swing.*;
import java.awt.*;
public class SimpleCalculator {
    private static double left = 0;          // first operand
    private static String op = "";           // pending operator
    private static boolean startNew = true;  // next digit starts a new number
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JTextField display = new JTextField("0");
            display.setEditable(false);
            display.setHorizontalAlignment(JTextField.RIGHT);
            display.setFont(new Font("Monospaced", Font.BOLD, 24));
            String[] keys = { "7","8","9","/", "4","5","6","*", "1","2","3","-", "C","0","=","+" };
            JPanel pad = new JPanel(new GridLayout(4, 4, 5, 5));
            for (String k : keys) {
                JButton b = new JButton(k);
                b.setFont(new Font("SansSerif", Font.BOLD, 18));
                b.addActionListener(e -> press(k, display));
                pad.add(b);
            }
            ((JComponent) frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
            frame.add(display, BorderLayout.NORTH);
            frame.add(pad, BorderLayout.CENTER);
            frame.setSize(280, 330);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    private static void press(String key, JTextField display) {
        if (key.matches("[0-9]")) {
            display.setText(startNew ? key : display.getText() + key);
            startNew = false;
        } else if (key.equals("C")) {
            display.setText("0"); left = 0; op = ""; startNew = true;
        } else if (key.equals("=")) {
            display.setText(format(calculate(Double.parseDouble(display.getText()))));
            op = ""; startNew = true;
        } else {                                              // + - * /
            left = Double.parseDouble(display.getText());
            op = key; startNew = true;
        }
    }
    private static double calculate(double right) {
        switch (op) {
            case "+": return left + right;
            case "-": return left - right;
            case "*": return left * right;
            case "/": return right == 0 ? Double.NaN : left / right;
            default:  return right;
        }
    }
    private static String format(double v) {
        if (Double.isNaN(v)) return "Error";
        return v == Math.rint(v) ? String.valueOf((long) v) : String.valueOf(v);
    }
}
