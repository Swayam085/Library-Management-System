import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            // Use the native system look and feel for a professional appearance
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialize backend Library
        Library lib = new Library();
        
        // Launch GUI safely
        SwingUtilities.invokeLater(() -> {
            LibraryGUI gui = new LibraryGUI(lib);
            gui.setVisible(true);
        });
    }
}
