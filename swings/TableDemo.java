import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TableDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JTable Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            String[] columns = { "Roll No", "Name", "Branch", "CGPA" };
            Object[][] data = {
                { 101, "Asha",  "CSE", 8.9 },
                { 102, "Ravi",  "ECE", 8.2 },
                { 103, "Meena", "CSE", 9.1 },
                { 104, "Kiran", "ME",  7.8 }
            };
            DefaultTableModel model = new DefaultTableModel(data, columns);   // the data (model)
            JTable table = new JTable(model);                                 // the view
            table.setAutoCreateRowSorter(true);                               // click header to sort
            table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            JLabel info = new JLabel("Select a row");
            table.getSelectionModel().addListSelectionListener(e -> {
                int row = table.getSelectedRow();
                if (!e.getValueIsAdjusting() && row >= 0)
                    info.setText("Selected student: " + table.getValueAt(row, 1));
            });

            JButton add = new JButton("Add Row");
            add.addActionListener(e -> model.addRow(new Object[] { 105, "Divya", "IT", 8.5 }));

            frame.add(new JScrollPane(table), BorderLayout.CENTER);            // needed for headers
            JPanel south = new JPanel(new BorderLayout());
            south.add(info, BorderLayout.CENTER);
            south.add(add, BorderLayout.EAST);
            frame.add(south, BorderLayout.SOUTH);
            frame.setSize(440, 220);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
