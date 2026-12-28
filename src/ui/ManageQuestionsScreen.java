
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.QuestionDAO;
import model.Question;

public class ManageQuestionsScreen extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private QuestionDAO dao;

    public ManageQuestionsScreen() {

        dao = new QuestionDAO();

        setTitle("PICK ONE - Manage Questions");
        setSize(800, 450);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        // Main panel
        JPanel panel = new JPanel(
            new BorderLayout(15, 15)
        );

        panel.setBackground(
            new Color(255, 225, 235)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(
                20, 20, 20, 20
            )
        );

        // Heading
        JLabel title = new JLabel(
            "MANAGE QUESTIONS",
            JLabel.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        title.setForeground(
            new Color(190, 70, 120)
        );

        // Table
        String[] columns = {
            "ID", "Question", "Option A", "Option B"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(30);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(350);
        table.getColumnModel().getColumn(2).setPreferredWidth(160);
        table.getColumnModel().getColumn(3).setPreferredWidth(160);

        JScrollPane scrollPane =
            new JScrollPane(table);

        // Delete button
        JButton deleteButton =
            new JButton("DELETE SELECTED QUESTION");

        deleteButton.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        deleteButton.setBackground(
            new Color(255, 240, 170)
        );

        // Delete button action
        deleteButton.addActionListener(e -> {

            int selectedRow =
                table.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select a question first!"
                );

                return;
            }

            int id = (int) model.getValueAt(
                selectedRow, 0
            );

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this question?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                try {

                    dao.deleteQuestion(id);

                    JOptionPane.showMessageDialog(
                        this,
                        "Question deleted successfully!"
                    );

                    loadQuestions();

                } catch (SQLException ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Cannot delete this question because it has saved answers.",
                        "Deletion Failed",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });

        // Add components
        panel.add(title, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(deleteButton, BorderLayout.SOUTH);

        add(panel);

        loadQuestions();
    }

    // Load questions from database
    private void loadQuestions() {

        model.setRowCount(0);

        ArrayList<Question> questions =
            dao.getAllQuestions();

        for (Question q : questions) {

            Object[] row = {
                q.getId(),
                q.getQuestionText(),
                q.getOptionA(),
                q.getOptionB()
            };

            model.addRow(row);
        }
    }
}
