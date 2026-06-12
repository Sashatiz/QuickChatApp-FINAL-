
/**
 *
 * @author sasha
 */
import java.util.UUID;

public class Message {

    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;

    public Message(String recipient, String messageText, int messageNum) {

        this.messageID = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash(messageNum);
    }

    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public boolean checkMessageLength() {
        return messageText.length() <= 250;
    }

    public boolean checkRecipientCell() {
        return recipient.matches("^\\+27\\d{9}$");
    }

    public String createMessageHash(int messageNum) {

        String[] words = messageText.trim().split("\\s+");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return messageID.substring(0, 2).toUpperCase()
                + ":" + messageNum
                + ":" + firstWord + lastWord;
    }

    public String printMessage() {

        return "Message ID: " + messageID
                + "\nHash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + messageText;
    }
}