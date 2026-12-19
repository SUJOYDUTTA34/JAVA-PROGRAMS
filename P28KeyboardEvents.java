import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class P28KeyboardEvents {
    static JPanel createPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField input = new JTextField(30);
        JLabel pressed = new JLabel("Pressed: ");
        JLabel typed = new JLabel("Typed: ");
        JLabel released = new JLabel("Released: ");

        input.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                pressed.setText("Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            @Override
            public void keyTyped(KeyEvent e) {
                typed.setText("Typed: " + e.getKeyChar());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                released.setText("Released: " + KeyEvent.getKeyText(e.getKeyCode()));
            }
        });

        panel.add(new JLabel("Type in the box to see keyboard events."));
        panel.add(input);
        panel.add(pressed);
        panel.add(typed);
        panel.add(released);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Keyboard Events");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(createPanel());
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
