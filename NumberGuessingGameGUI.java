import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGameGUI extends JFrame {
    private int numberToGuess;
    private int attempts;
    private int score;

    private JTextField guessField;
    private JLabel messageLabel;
    private JLabel scoreLabel;
    private JButton checkButton;
    private JButton newGameButton;

    public NumberGuessingGameGUI() {
        setTitle("Number Guessing Game 🎮");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center

        initComponents();
        startNewGame();
    }

    private void initComponents() {
        guessField = new JTextField(10);
        messageLabel = new JLabel("Guess a number between 1 and 100");
        scoreLabel = new JLabel("Score: 0");

        checkButton = new JButton("Check");
        newGameButton = new JButton("New Game");

        checkButton.addActionListener(e -> checkGuess());
        newGameButton.addActionListener(e -> startNewGame());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(messageLabel);
        panel.add(new JLabel("Enter your guess:"));
        panel.add(guessField);
        panel.add(checkButton);
        panel.add(newGameButton);
        panel.add(scoreLabel);

        add(panel);
    }

    private void startNewGame() {
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;
        guessField.setText("");
        messageLabel.setText("New round started! Guess a number between 1 and 100");
    }

    private void checkGuess() {
        String input = guessField.getText();
        try {
            int guess = Integer.parseInt(input);
            attempts++;

            if (guess == numberToGuess) {
                score++;
                messageLabel.setText("🎉 Correct! You guessed it in " + attempts + " attempts.");
                scoreLabel.setText("Score: " + score);
                JOptionPane.showMessageDialog(this, "Correct! You guessed it in " + attempts + " attempts.");
            } else if (guess < numberToGuess) {
                messageLabel.setText("📉 Too low! Try again.");
            } else {
                messageLabel.setText("📈 Too high! Try again.");
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("❌ Invalid input. Please enter a number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NumberGuessingGameGUI game = new NumberGuessingGameGUI();
            game.setVisible(true);
        });
    }
}