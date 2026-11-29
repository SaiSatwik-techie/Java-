import javax.swing.*;
import java.awt.FlowLayout;

// Legacy-style applet. JApplet is deprecated for removal; browsers no longer run applets.
public class AppletDemo extends JApplet {
    private JLabel status;
    private int clicks = 0;

    @Override public void init() {                     // called once, when the applet is loaded
        System.out.println("init()");
        status = new JLabel("init() has created this GUI");
        JButton button = new JButton("Click me");
        button.addActionListener(e -> status.setText("Clicked " + (++clicks) + " time(s)"));
        setLayout(new FlowLayout());                   // forwarded to the content pane
        add(status);
        add(button);
    }
    @Override public void start()   { System.out.println("start()"); }    // each time page is shown
    @Override public void stop()    { System.out.println("stop()"); }     // page hidden / left
    @Override public void destroy() { System.out.println("destroy()"); }  // applet is unloaded

    // Stand-alone host so the applet can be run on a modern JDK without a browser
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("AppletDemo (hosted in a JFrame)");
            AppletDemo applet = new AppletDemo();
            frame.add(applet);
            frame.setSize(360, 120);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            applet.init();                             // what the browser used to do
            applet.start();
            frame.revalidate();
        });
    }
}
