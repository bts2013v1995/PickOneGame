
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import dao.AnswerDAO;
import model.Answer;

public class HistoryScreen extends JFrame {

    public HistoryScreen() {

        setTitle("PICK ONE - Answer History");
        setSize(750, 450);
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
            "YOUR ANSWER HISTORY",
            JLabel.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        title.setForeground(
            new Color(190, 70, 120)
        );

        // Table columns
        String[] columns = {
            "ID",
            "Question",
            "Selected Option",
            "Date & Time"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0) {

                @Override
                public boolean isCellEditable(
                    int row, int column
                ) {
                    return false;
                }
            };

        // Retrieve answers from database
        AnswerDAO dao = new AnswerDAO();

        ArrayList<Answer> answers =
            dao.getAllAnswers();

        // Add records to table
        for (Answer answer : answers) {

            Object[] row = {
                answer.getId(),
                answer.getQuestionText(),
                answer.getSelectedOption(),
                answer.getAnsweredAt()
            };

            model.addRow(row);
        }

        // Create JTable
        JTable table = new JTable(model);

        table.setRowHeight(30);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(350);
        table.getColumnModel().getColumn(2).setPreferredWidth(160);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);
        
        table.setAutoResizeMode(
        	    JTable.AUTO_RESIZE_OFF
        	);

        table.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane =
            new JScrollPane(table);

        // Bottom panel
        JLabel countLabel = new JLabel(
            "Total Answers: " + answers.size()
        );

        countLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        // Add components
        panel.add(title, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(countLabel, BorderLayout.SOUTH);

        add(panel);
    }
}
