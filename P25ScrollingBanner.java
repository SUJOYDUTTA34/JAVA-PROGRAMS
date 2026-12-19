import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// Standalone Swing version of the scrolling banner applet.
public final class P25ScrollingBanner extends JPanel {
    private static final long serialVersionUID = 1L;
    private final String message = "Welcome to the Java Lab!";
    private int x;

    public P25ScrollingBanner() {
        setPreferredSize(new Dimension(650, 120));
        setBackground(new Color(20, 40, 75));
        setForeground(Color.WHITE);
        setFont(new Font("SansSerif", Font.BOLD, 26));
    }

    void moveMessage() {
        x += 2;
        if (x > getWidth()) {
            x = -getFontMetrics(getFont()).stringWidth(message);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(getForeground());
        g.drawString(message, x, (getHeight() + g.getFontMetrics().getAscent()) / 2);
    }

    void startScrolling() {
        Thread worker = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    // Swing components must be updated on the event dispatch thread.
                    SwingUtilities.invokeLater(this::moveMessage);
                    Thread.sleep(20);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.setDaemon(true);
        worker.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Scrolling Banner");
            P25ScrollingBanner banner = new P25ScrollingBanner();
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(banner);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            banner.startScrolling();
        });
    }
}
