import javax.swing.*;
import java.awt.*;

public class WishCardGenerator {
    public static void main(String[] args) {
        JFrame window = new JFrame("Wish Card Generator");
        window.setSize(400, 350);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());

        JTextField nameInput = new JTextField(20);
        JTextArea messageInput = new JTextArea(5, 20);
        JButton generateButton = new JButton("Generate Wish Card");

        JTextArea cardOutput = new JTextArea(6, 30);
        cardOutput.setEditable(false);
        cardOutput.setBackground(new Color(255, 250, 240));

        generateButton.addActionListener(e -> {
            String name = nameInput.getText();
            String message = messageInput.getText();
            cardOutput.setText("🎉 Dear " + name + ",\n\n" + message + "\n\nWith love from Janavi 🎉");
        });

        window.add(new JLabel("Your Name:"));
        window.add(nameInput);
        window.add(new JLabel("Your Message:"));
        window.add(new JScrollPane(messageInput));
        window.add(generateButton);
        window.add(new JScrollPane(cardOutput));

        window.setVisible(true);
    }
}
