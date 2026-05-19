package proga1;
import javax.swing.JOptionPane;

public class PROGA1 {
    public static void main(String[] args) {
        
        JOptionPane.showMessageDialog(null, "=== Registration ===");
        
        String firstName = JOptionPane.showInputDialog(null, "Enter first name:");
        String lastName = JOptionPane.showInputDialog(null, "Enter last name:");
        String username = JOptionPane.showInputDialog(null, "Enter username (must contain '_' and be max 5 chars):");
        String password = JOptionPane.showInputDialog(null, "Enter password (min 8 chars, capital, number, special char):");
        String cellPhone = JOptionPane.showInputDialog(null, "Enter cell phone number (with international code e.g. +27...):");
        
        Login login = new Login(firstName, lastName, username, password, cellPhone);
        JOptionPane.showMessageDialog(null, login.registerUser());
        
        JOptionPane.showMessageDialog(null, "=== Login ===");
        
        String enteredUsername = JOptionPane.showInputDialog(null, "Enter username:");
        String enteredPassword = JOptionPane.showInputDialog(null, "Enter password:");
        
        JOptionPane.showMessageDialog(null, login.returnLoginStatus(enteredUsername, enteredPassword));
    }
}