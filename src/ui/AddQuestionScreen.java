
package ui;

import javax.swing.*;
import java.awt.*;

import dao.QuestionDAO;

public class AddQuestionScreen extends JFrame {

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

    public AddQuestionScreen() {

        setTitle("PICK ONE! - Add Question");
        setSize(850, 650);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        setMinimumSize(new Dimension(700, 550));

        // Main panel
        JPanel mainPanel = new JPanel(
            new BorderLayout(20, 20)
        );

        mainPanel.setBackground(SKY_BLUE);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(
                30, 55, 30, 55
            )
        );

        // Header
        JPanel headerPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        headerPanel.setOpaque(false);

        JLabel title = new JLabel(
            "ADD A QUESTION",
            SwingConstants.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 36)
        );

        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Create a fun new Would You Rather question!",
            SwingConstants.CENTER
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        subtitle.setForeground(NAVY);

        headerPanel.add(title);
        headerPanel.add(subtitle);

        // Form panel
        JPanel formPanel = new JPanel(
            new GridBagLayout()
        );

        formPanel.setBackground(CREAM);

        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(235, 220, 190), 1
                ),
                BorderFactory.createEmptyBorder(
                    35, 40, 35, 40
                )
            )
        );

        GridBagConstraints gbc =
            new GridBagConstraints();

        gbc.insets = new Insets(15, 12, 15, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Question label
        JLabel questionLabel = createLabel(
            "YOUR QUESTION"
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;

        formPanel.add(questionLabel, gbc);

        // Question field
        JTextField questionField =
            createTextField();

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        formPanel.add(questionField, gbc);

        // Option A
        JLabel optionALabel = createLabel(
            "OPTION A"
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;

        formPanel.add(optionALabel, gbc);

        JTextField optionAField =
            createTextField();

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        formPanel.add(optionAField, gbc);

        // Option B
        JLabel optionBLabel = createLabel(
            "OPTION B"
        );

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;

        formPanel.add(optionBLabel, gbc);

        JTextField optionBField =
            createTextField();

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        formPanel.add(optionBField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 2, 25, 0)
        );

        buttonPanel.setOpaque(false);

        JButton saveButton =
            new JButton("SAVE QUESTION");

        JButton cancelButton =
            new JButton("CANCEL");

        styleButton(saveButton, PEACH);
        styleButton(cancelButton, TEAL);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // Form layout
        JPanel contentPanel = new JPanel(
            new BorderLayout(15, 25)
        );

        contentPanel.setOpaque(false);

        contentPanel.add(
            formPanel,
            BorderLayout.CENTER
        );

        contentPanel.add(
            buttonPanel,
            BorderLayout.SOUTH
        );

        // Footer
        JLabel footer = new JLabel(
            "LET'S MAKE THE GAME MORE FUN!",
            SwingConstants.CENTER
        );

        footer.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        footer.setForeground(NAVY);

        mainPanel.add(
            headerPanel,
            BorderLayout.NORTH
        );

        mainPanel.add(
            contentPanel,
            BorderLayout.CENTER
        );

        mainPanel.add(
            footer,
            BorderLayout.SOUTH
        );

        add(mainPanel);

        // Save button action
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
                    "Please fill in all fields!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (optionA.equalsIgnoreCase(optionB)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Option A and Option B must be different!",
                    "Invalid Options",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            QuestionDAO dao = new QuestionDAO();

            dao.addQuestion(
                question, optionA, optionB
            );

            JOptionPane.showMessageDialog(
                this,
                "Question added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
        });

        // Cancel button action
        cancelButton.addActionListener(
            e -> dispose()
        );
    }

    // Label styling
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        label.setForeground(NAVY);

        return label;
    }

    // Text field styling
    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setFont(
            new Font("Arial", Font.PLAIN, 17)
        );

        field.setForeground(NAVY);

        field.setBackground(Color.WHITE);

        field.setCaretColor(NAVY);

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(190, 210, 220), 1
                ),
                BorderFactory.createEmptyBorder(
                    12, 12, 12, 12
                )
            )
        );

        field.setPreferredSize(
            new Dimension(350, 55)
        );

        return field;
    }

    // Button styling
    private void styleButton(
        JButton button, Color color
    ) {

        button.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        button.setBackground(color);

        button.setForeground(NAVY);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
            new Dimension(200, 60)
        );
    }
}
