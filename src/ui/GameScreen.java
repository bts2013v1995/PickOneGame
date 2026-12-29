
package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.sql.SQLException;

import dao.QuestionDAO;
import dao.AnswerDAO;
import model.Question;

public class GameScreen extends JFrame {

    private JLabel questionLabel;
    private JButton optionAButton;
    private JButton optionBButton;

    private Question currentQuestion;

    private QuestionDAO questionDAO;
    private AnswerDAO answerDAO;

    // Colour palette
    private final Color SKY_BLUE =
        new Color(205, 239, 255);

    private final Color NAVY =
        new Color(48, 65, 105);

    private final Color PEACH =
        new Color(255, 173, 112);

    private final Color TEAL =
        new Color(83, 190, 190);

    private final Color CREAM =
        new Color(255, 250, 235);

    public GameScreen() {

        questionDAO = new QuestionDAO();
        answerDAO = new AnswerDAO();

        setTitle("PICK ONE! - Would You Rather?");
        setSize(1200, 850);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        setMinimumSize(new Dimension(900, 700));

        // Main panel
        JPanel mainPanel = new JPanel(
            new BorderLayout(20, 20)
        );

        mainPanel.setBackground(SKY_BLUE);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(
                15, 45, 15, 45
            )
        );

        // Header
        JPanel headerPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        headerPanel.setOpaque(false);

        JLabel title = new JLabel(
            "WOULD YOU RATHER?",
            SwingConstants.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 40)
        );

        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Two choices. One decision!",
            SwingConstants.CENTER
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 23)
        );

        subtitle.setForeground(NAVY);

        headerPanel.add(title);
        headerPanel.add(subtitle);

        // Centre content
        JPanel centerPanel = new JPanel(
            new GridBagLayout()
        );

        centerPanel.setOpaque(false);

        GridBagConstraints gbc =
            new GridBagConstraints();

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(12, 0, 12, 0);

        // Question card
        JPanel questionCard = new JPanel(
            new BorderLayout()
        );

        questionCard.setBackground(CREAM);

        questionCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(235, 220, 190), 1
                ),
                BorderFactory.createEmptyBorder(
                    35, 25, 35, 25
                )
            )
        );

        questionLabel = new JLabel(
            "Loading question...",
            SwingConstants.CENTER
        );

        questionLabel.setFont(
            new Font("Arial", Font.BOLD, 29)
        );

        questionLabel.setForeground(NAVY);

        questionCard.add(
            questionLabel,
            BorderLayout.CENTER
        );

        gbc.gridy = 0;
        gbc.weighty = 0.35;

        centerPanel.add(questionCard, gbc);

        // Instruction
        JLabel instruction = new JLabel(
            "MAKE YOUR PICK!",
            SwingConstants.CENTER
        );

        instruction.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        instruction.setForeground(NAVY);

        gbc.gridy = 1;
        gbc.weighty = 0.10;

        centerPanel.add(instruction, gbc);

        // Option buttons
        JPanel optionsPanel = new JPanel(
            new GridLayout(1, 2, 45, 0)
        );

        optionsPanel.setOpaque(false);

        optionAButton = new JButton();
        optionBButton = new JButton();

        styleOptionButton(
            optionAButton, PEACH
        );

        styleOptionButton(
            optionBButton, TEAL
        );

        optionAButton.addActionListener(
            e -> saveChoice("A")
        );

        optionBButton.addActionListener(
            e -> saveChoice("B")
        );

        optionsPanel.add(optionAButton);
        optionsPanel.add(optionBButton);

        gbc.gridy = 2;
        gbc.weighty = 0.55;
        gbc.insets = new Insets(15, 0, 15, 0);

        centerPanel.add(optionsPanel, gbc);

        // Footer
        JLabel footer = new JLabel(
            "THERE'S NO WRONG ANSWER!",
            SwingConstants.CENTER
        );

        footer.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        footer.setForeground(NAVY);

        // Separate footer panel
        JPanel footerPanel = new JPanel(
            new BorderLayout()
        );

        footerPanel.setOpaque(false);

        footerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                10, 0, 10, 0
            )
        );

        footerPanel.add(
            footer,
            BorderLayout.CENTER
        );

        // Main layout
        mainPanel.add(
            headerPanel,
            BorderLayout.NORTH
        );

        mainPanel.add(
            centerPanel,
            BorderLayout.CENTER
        );

        mainPanel.add(
            footerPanel,
            BorderLayout.SOUTH
        );

        add(mainPanel);

        showRandomQuestion();
    }

    // Option button styling
    private void styleOptionButton(
        JButton button, Color color
    ) {

        button.setFont(
            new Font("Arial", Font.BOLD, 27)
        );

        button.setBackground(color);
        button.setForeground(NAVY);

        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);

        button.setBorder(
            BorderFactory.createEmptyBorder(
                25, 25, 25, 25
            )
        );

        // Centre option text
        button.setHorizontalAlignment(
            SwingConstants.CENTER
        );

        button.setVerticalAlignment(
            SwingConstants.CENTER
        );

        button.setHorizontalTextPosition(
            SwingConstants.CENTER
        );

        button.setVerticalTextPosition(
            SwingConstants.CENTER
        );

        button.setMargin(
            new Insets(20, 20, 20, 20)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // Load random question
    private void showRandomQuestion() {

        ArrayList<Question> questions =
            questionDAO.getAllQuestions();

        if (questions.isEmpty()) {

            questionLabel.setText(
                "No questions available!"
            );

            optionAButton.setText("");
            optionBButton.setText("");

            optionAButton.setEnabled(false);
            optionBButton.setEnabled(false);

            return;
        }

        Random random = new Random();

        int index = random.nextInt(
            questions.size()
        );

        currentQuestion = questions.get(index);

        questionLabel.setText(
            "<html><div style='text-align:center;'>"
            + currentQuestion.getQuestionText()
            + "</div></html>"
        );

        optionAButton.setText(
            currentQuestion.getOptionA()
        );

        optionBButton.setText(
            currentQuestion.getOptionB()
        );

        optionAButton.setEnabled(true);
        optionBButton.setEnabled(true);
    }

    // Save selected answer
    private void saveChoice(String choice) {

        try {

            answerDAO.saveAnswer(
                currentQuestion.getId(),
                choice
            );

            JOptionPane.showMessageDialog(
                this,
                "Your choice has been saved!"
            );

            showRandomQuestion();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not save your answer!"
            );

            e.printStackTrace();
        }
    }
}
