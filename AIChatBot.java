import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AIChatBot extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private HashMap<String, String> responses;

    public AIChatBot() {
        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        initializeResponses();

        chatArea.append("Bot: Hello! I am your AI ChatBot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }

    private void initializeResponses() {
        responses = new HashMap<>();

        responses.put("hello", "Hello! How can I help you?");
        responses.put("hi", "Hi! Nice to meet you.");
        responses.put("how are you", "I am doing great. Thank you!");
        responses.put("what is your name", "I am an AI ChatBot.");
        responses.put("who created you", "I was created using Java.");
        responses.put("java", "Java is a popular object-oriented programming language.");
        responses.put("python", "Python is widely used in AI, Data Science and Web Development.");
        responses.put("machine learning", "Machine Learning enables systems to learn from data.");
        responses.put("artificial intelligence", "AI is the simulation of human intelligence by machines.");
        responses.put("bye", "Goodbye! Have a great day.");
    }

    private String getBotResponse(String userInput) {

        userInput = userInput.toLowerCase().trim();

        for (String key : responses.keySet()) {
            if (userInput.contains(key)) {
                return responses.get(key);
            }
        }

        return "Sorry, I don't understand that. Please try another question.";
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userText = inputField.getText().trim();

        if (!userText.isEmpty()) {

            chatArea.append("You: " + userText + "\n");

            String botResponse = getBotResponse(userText);

            chatArea.append("Bot: " + botResponse + "\n\n");

            inputField.setText("");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AIChatBot();
        });
    }
}