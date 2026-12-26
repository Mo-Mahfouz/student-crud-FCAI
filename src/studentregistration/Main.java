package studentregistration;

import javax.swing.SwingUtilities;

/**
 * Entry point of the Student Registration application.
 *
 * Student: Mohamed Esawy Mohamed
 * ID:      2431081
 */
public class Main {

    public static void main(String[] args) {
        // Swing components must be created on the Event Dispatch Thread.
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
