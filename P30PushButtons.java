import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class P30PushButtons {
    private int count;
    private final JLabel display = new JLabel("Count: 0", JLabel.CENTER);

    private void setCount(int value) {
        count = value;
        display.setText("Count: " + count);
    }

    JPanel createPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        display.setFont(new Font("SansSerif", Font.BOLD, 24));

        JButton decrease = new JButton("Decrease");
        JButton increase = new JButton("Increase");
        JButton reset = new JButton("Reset");
        decrease.addActionListener(event -> setCount(count - 1));
        increase.addActionListener(event -> setCount(count + 1));
        reset.addActionListener(event -> setCount(0));

        JPanel buttons = new JPanel();
        buttons.add(decrease);
        buttons.add(increase);
        buttons.add(reset);
        panel.add(display, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Push Buttons");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(new P30PushButtons().createPanel());
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
