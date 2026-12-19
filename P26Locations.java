import java.awt.GridLayout;
import java.io.File;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

// A standalone application has no hosting web page. Choose an existing
// document to display its URL alongside the location of the Java code.
public class P26Locations {
    static JPanel createPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        URL code = P26Locations.class.getResource("P26Locations.class");
        JTextField codeLocation = new JTextField(String.valueOf(code), 55);
        codeLocation.setEditable(false);
        JTextField documentLocation = new JTextField("No document selected");
        documentLocation.setEditable(false);

        JButton choose = new JButton("Choose a document");
        choose.addActionListener(event -> {
            JFileChooser dialog = new JFileChooser(new File("."));
            if (dialog.showOpenDialog(panel) == JFileChooser.APPROVE_OPTION) {
                File document = dialog.getSelectedFile();
                documentLocation.setText(document.toURI().toASCIIString());
                documentLocation.setCaretPosition(0);
            }
        });

        panel.add(new JLabel("Java class URL"));
        panel.add(codeLocation);
        panel.add(new JLabel("Document URL"));
        panel.add(documentLocation);
        panel.add(choose);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Code and Document Locations");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.add(createPanel());
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
