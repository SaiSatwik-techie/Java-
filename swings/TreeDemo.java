import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class TreeDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JTree Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            DefaultMutableTreeNode root = new DefaultMutableTreeNode("University");
            DefaultMutableTreeNode eng = new DefaultMutableTreeNode("Engineering");
            DefaultMutableTreeNode sci = new DefaultMutableTreeNode("Sciences");
            for (String d : new String[] { "CSE", "ECE", "Mechanical" })
                eng.add(new DefaultMutableTreeNode(d));          // child nodes
            for (String d : new String[] { "Mathematics", "Physics" })
                sci.add(new DefaultMutableTreeNode(d));
            root.add(eng);
            root.add(sci);

            JTree tree = new JTree(root);
            for (int i = 0; i < tree.getRowCount(); i++) tree.expandRow(i);   // open all branches

            JLabel info = new JLabel("Select a node");
            tree.addTreeSelectionListener(e -> {
                DefaultMutableTreeNode node =
                    (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                if (node != null)
                    info.setText("Selected: " + node + " | level " + node.getLevel()
                                 + " | leaf: " + node.isLeaf());
            });

            frame.add(new JScrollPane(tree), BorderLayout.CENTER);
            frame.add(info, BorderLayout.SOUTH);
            frame.setSize(380, 280);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
