import java.util.regex.*;
import javax.swing.*;


public class Login {
    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;
    
    public boolean checkUserName(String username){
        return username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(String password){
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
    }
    
    public boolean checkCellPhoneNumber(String cellNumber){
        return cellNumber.matches("^\\+27\\d{9}$");
    }
    
    public boolean registerUser(){
        firstName = JOptionPane.showInputDialog("Enter your First Name:");
        lastName = JOptionPane.showInputDialog("Enter your Last Name:");
        username = JOptionPane.showInputDialog("Enter username:");
        if (!checkUserName(username)) {
            JOptionPane.showMessageDialog(null, "Username is not correctly formatted...");
            return false;
        }
        JOptionPane.showMessageDialog(null, "Username successfully captured.");

        password = JOptionPane.showInputDialog("Enter password:");
        if (!checkPasswordComplexity(password)) {
            JOptionPane.showMessageDialog(null, "Password is not correctly formatted...");
            return false;
        }
        JOptionPane.showMessageDialog(null, "Password successfully captured.");

        cellNumber = JOptionPane.showInputDialog("Enter SA Cell Number (e.g. +27831234567):");
        if (!checkCellPhoneNumber(cellNumber)) {
            JOptionPane.showMessageDialog(null, "Cell phone number incorrectly formatted...");
            return false;
        }
        JOptionPane.showMessageDialog(null, "Cell phone number successfully added.");
        return true;
    }

    public boolean loginUser() {
        String user = JOptionPane.showInputDialog("Enter your username to login:");
        String pass = JOptionPane.showInputDialog("Enter your password to login:");
        return user.equals(username) && pass.equals(password);
    }

    public String returnLoginStatus() {
        return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
    }
}
