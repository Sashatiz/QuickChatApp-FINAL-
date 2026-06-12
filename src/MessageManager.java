import javax.swing.*;
import java.io.*;
import java.util.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class MessageManager {
    private final ArrayList<Message> sentMessages = new ArrayList<>();
    private final ArrayList<Message> storedMessages  = new ArrayList<>();
    private final ArrayList<Message> discardedMessages = new ArrayList<>();
    
    public void runMessageMenu() {
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat");
        int numMessages = Integer.parseInt(JOptionPane.showInputDialog("Enter number of messages to send:"));

        for (int i = 0; i < numMessages; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient (+27...):");
            String messageText = JOptionPane.showInputDialog("Enter your message:");

            Message msg = new Message(recipient, messageText, i + 1);
            String[] options = {"Send", "Store", "Discard"};
            int choice = JOptionPane.showOptionDialog(null, "Choose message option",
                    "Message", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    options, options[0]);

            switch (choice) {
                
                case 0 -> { // Send
                    if (!msg.checkMessageLength()) {
                        int excess = messageText.length() -250;
                        JOptionPane.showMessageDialog(null, "Message exceeds 250 charaters by" + excess + "characters.");
                    }
                    sentMessages.add(msg);
                    JOptionPane.showMessageDialog(null, msg.printMessage());
                    continue;
                }
                case 1 -> {
                    storedMessages.add(msg);
                    storeToJson(msg);
                    JOptionPane.showMessageDialog(null, "Message stored successfully.");
                    
                }
                
                case 2 -> {
                    if (!msg.checkRecipientCell()){
                        JOptionPane.showMessageDialog(null, "Cell phone number is incorrectly formatted");
                        continue;
                    }
                }
                case 3 -> discardedMessages.add(msg);
            }
        }
        
        JOptionPane.showMessageDialog(null, "Total messages sent: " + sentMessages.size());
        showReport();
    }

    public void storeToJson(Message message) {
        JSONArray msgArray = new JSONArray();
        JSONObject obj = new JSONObject();
        obj.put("MessageID", message.getMessageID());
        obj.put("Recipient", message.getRecipient());
        obj.put("Message", message.getMessageText());
        obj.put("Hash", message.getMessageHash());
        msgArray.add(obj);

        try (FileWriter file = new FileWriter("storedMessages.json", true)) {
            file.write(msgArray.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showReport() {
        StringBuilder report = new StringBuilder("Message Report:\n");
        for (Message msg : sentMessages) {
            report.append(msg.printMessage()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, report.toString());
    }
}