
package ui;

import javax.swing.*;
import java.awt.*;

public class HomeScreen extends JFrame {

    public HomeScreen() {

        // Window settings
        setTitle("PICK ONE!");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 225, 235));
        panel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel(
            "PICK ONE!", JLabel.CENTER
        );

        title.setFont(new Font("Arial",
            Font.BOLD, 38));

        title.setForeground(new Color(190, 70, 120));

        // Subtitle
        JLabel subtitle = new JLabel(
            "Would You Rather?", JLabel.CENTER
        );

        subtitle.setFont(new Font("Arial",
            Font.PLAIN, 20));

        // Button panel
        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(
            new Color(255, 225, 235)
        );

        buttonPanel.setLayout(
            new GridLayout(5, 1, 15, 15)
        );

        // Buttons
        JButton playButton =
            new JButton("PLAY GAME");

        JButton addButton =
            new JButton("ADD QUESTIONS");

        JButton historyButton =
            new JButton("ANSWER HISTORY");

        JButton exitButton =
            new JButton("EXIT");
        
        JButton manageButton =
        	    new JButton("MANAGE QUESTIONS");

        // Button styling
        JButton[] buttons = {
        	    playButton,
        	    addButton,
        	    historyButton,
        	    manageButton,
        	    exitButton
        	};

        for (JButton button : buttons) {

            button.setFont(new Font(
                "Arial", Font.BOLD, 16
            ));

            button.setBackground(
                new Color(255, 240, 170)
            );

            button.setForeground(
                new Color(110, 75, 55)
            );

            button.setFocusPainted(false);
        }

        // Button actions (temporary)
        playButton.addActionListener(e -> {
            GameScreen game = new GameScreen();
            game.setVisible(true);
        });

        addButton.addActionListener(e -> {

            AddQuestionScreen screen = new AddQuestionScreen();

            screen.setVisible(true);

        });

        historyButton.addActionListener(e -> {

            HistoryScreen history =
                new HistoryScreen();

            history.setVisible(true);

        });
        
        manageButton.addActionListener(e -> {

            ManageQuestionsScreen screen =
                new ManageQuestionsScreen();

            screen.setVisible(true);

        });

        exitButton.addActionListener(e ->
            System.exit(0)
        );

        // Add buttons to panel
        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        // Layout
        JPanel topPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        topPanel.setBackground(
            new Color(255, 225, 235)
        );

        topPanel.add(title);
        topPanel.add(subtitle);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        // Window margin
        panel.setBorder(
            BorderFactory.createEmptyBorder(
                35, 65, 35, 65
            )
        );

        add(panel);
    }
}
