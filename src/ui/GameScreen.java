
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

    public GameScreen() {

        questionDAO = new QuestionDAO();
        answerDAO = new AnswerDAO();

        setTitle("PICK ONE - GAME");
        setSize(600, 400);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setBackground(
            new Color(255, 225, 235)
        );

        panel.setLayout(
            new GridLayout(4, 1, 15, 15)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(
                35, 40, 35, 40
            )
        );

        JLabel title = new JLabel(
            "WOULD YOU RATHER?",
            JLabel.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        title.setForeground(
            new Color(190, 70, 120)
        );

        questionLabel = new JLabel(
            "Loading question...",
            JLabel.CENTER
        );

        questionLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        optionAButton = new JButton();
        optionBButton = new JButton();

        styleButton(optionAButton);
        styleButton(optionBButton);

        optionAButton.addActionListener(
            e -> saveChoice("A")
        );

        optionBButton.addActionListener(
            e -> saveChoice("B")
        );

        panel.add(title);
        panel.add(questionLabel);
        panel.add(optionAButton);
        panel.add(optionBButton);

        add(panel);

        showRandomQuestion();
    }

    private void styleButton(JButton button) {

        button.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        button.setBackground(
            new Color(255, 240, 170)
        );

        button.setFocusPainted(false);
    }

    private void showRandomQuestion() {

        ArrayList<Question> questions =
            questionDAO.getAllQuestions();

        if (questions.isEmpty()) {

            questionLabel.setText(
                "No questions available!"
            );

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
            "<html><center>"
            + currentQuestion.getQuestionText()
            + "</center></html>"
        );

        optionAButton.setText(
            currentQuestion.getOptionA()
        );

        optionBButton.setText(
            currentQuestion.getOptionB()
        );
    }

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
