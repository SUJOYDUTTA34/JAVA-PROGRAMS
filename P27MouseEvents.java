import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class P27MouseEvents {
    static JPanel createPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel area = new JPanel();
        area.setPreferredSize(new Dimension(460, 240));
        area.setBackground(new Color(215, 235, 255));
        JLabel status = new JLabel("Click or drag inside the blue area.", JLabel.CENTER);

        MouseAdapter listener = new MouseAdapter() {
            private void show(String action, MouseEvent e) {
                status.setText(action + " at (" + e.getX() + ", " + e.getY() + ")");
            }

            @Override public void mouseClicked(MouseEvent e)  { show("Clicked", e); }
            @Override public void mouseEntered(MouseEvent e)  { show("Entered", e); }
            @Override public void mouseExited(MouseEvent e)   { show("Exited", e); }
            @Override public void mousePressed(MouseEvent e)  { show("Pressed", e); }
            @Override public void mouseReleased(MouseEvent e) { show("Released", e); }
            @Override public void mouseDragged(MouseEvent e)  { show("Dragged", e); }
        };

        area.addMouseListener(listener);
        area.addMouseMotionListener(listener);
        panel.add(area, BorderLayout.CENTER);
        panel.add(status, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Mouse Events");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(createPanel());
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
