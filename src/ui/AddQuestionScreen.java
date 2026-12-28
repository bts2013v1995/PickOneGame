
package ui;

import javax.swing.*;
import java.awt.*;

import dao.QuestionDAO;

public class AddQuestionScreen extends JFrame {

    public AddQuestionScreen() {

        setTitle("Add Your Question");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setBackground(
            new Color(255, 225, 235)
        );

        panel.setLayout(
            new GridLayout(5, 2, 10, 20)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(
                30, 30, 30, 30
            )
        );

        JLabel title = new JLabel("ADD A QUESTION");

        JLabel questionLabel =
            new JLabel("Your Question:");

        JTextField questionField =
            new JTextField();

        JLabel optionALabel =
            new JLabel("Option A:");

        JTextField optionAField =
            new JTextField();

        JLabel optionBLabel =
            new JLabel("Option B:");

        JTextField optionBField =
            new JTextField();

        JButton saveButton =
            new JButton("SAVE QUESTION");

        JButton cancelButton =
            new JButton("CANCEL");

        title.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        saveButton.setBackground(
            new Color(255, 240, 170)
        );

        cancelButton.setBackground(
            new Color(255, 240, 170)
        );

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(questionLabel);
        panel.add(questionField);

        panel.add(optionALabel);
        panel.add(optionAField);

        panel.add(optionBLabel);
        panel.add(optionBField);

        panel.add(saveButton);
        panel.add(cancelButton);

        saveButton.addActionListener(e -> {

            String question =
                questionField.getText().trim();

            String optionA =
                optionAField.getText().trim();

            String optionB =
                optionBField.getText().trim();

            if (question.isEmpty()
                || optionA.isEmpty()
                || optionB.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!"
                );

                return;
            }

            QuestionDAO dao = new QuestionDAO();

            dao.addQuestion(
                question, optionA, optionB
            );

            JOptionPane.showMessageDialog(
                this,
                "Question added successfully!"
            );

            dispose();
        });

        cancelButton.addActionListener(
            e -> dispose()
        );

        add(panel);
    }
}
