/**
 *
 * @author sasha
 * @studentNumber st10497596
 * 
 */

import javax.swing.JOptionPane;

public class QuickChatApp {
    
    public static void main(String[] args) {
        
        Login login = new Login();
        
        if (login.registerUser()){
            
            if (login.loginUser()){
                
                JOptionPane.showMessageDialog(null, login.returnLoginStatus());
                
                MessageManager messageManager = new MessageManager();
                messageManager.runMessageMenu();
            } else {
                
                JOptionPane.showMessageDialog(null, "Username or password incorrect, please try again.");
            }
        }
    }
}
    
        