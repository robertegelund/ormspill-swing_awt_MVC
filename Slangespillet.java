import javax.swing.SwingUtilities;

public class Slangespillet {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Controller(12, 12, 10));
    }

}
