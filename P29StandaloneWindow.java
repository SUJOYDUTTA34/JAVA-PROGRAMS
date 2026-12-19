import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class P29StandaloneWindow {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("My Java Window");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(new JLabel("This window was created from main().", JLabel.CENTER));
            window.setSize(420, 200);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
