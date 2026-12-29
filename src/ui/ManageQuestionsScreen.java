
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.QuestionDAO;
import model.Question;

public class ManageQuestionsScreen extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private QuestionDAO dao;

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

    public ManageQuestionsScreen() {

        dao = new QuestionDAO();

        setTitle("PICK ONE! - Manage Questions");
        setSize(1100, 700);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        // MAIN PANEL
        JPanel mainPanel = new JPanel(
            new BorderLayout(20, 20)
        );

        mainPanel.setBackground(SKY_BLUE);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(
                25, 35, 25, 35
            )
        );

        // HEADER
        JPanel headerPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        headerPanel.setOpaque(false);

        JLabel title = new JLabel(
            "MANAGE QUESTIONS",
            SwingConstants.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 34)
        );

        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "View and manage your game questions",
            SwingConstants.CENTER
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        subtitle.setForeground(NAVY);

        headerPanel.add(title);
        headerPanel.add(subtitle);

        // TABLE MODEL
        String[] columns = {
            "ID", "QUESTION", "OPTION A", "OPTION B"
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

        table.setRowHeight(45);

        table.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        table.setForeground(NAVY);

        table.setBackground(CREAM);

        table.setSelectionBackground(
            new Color(190, 225, 240)
        );

        table.setSelectionForeground(NAVY);

        table.setShowGrid(true);

        table.setGridColor(
            new Color(225, 225, 215)
        );

        table.setIntercellSpacing(
            new Dimension(1, 1)
        );

        table.setFillsViewportHeight(true);

        // TABLE HEADER
        JTableHeader tableHeader =
            table.getTableHeader();

        tableHeader.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        tableHeader.setBackground(TEAL);

        tableHeader.setForeground(NAVY);

        tableHeader.setPreferredSize(
            new Dimension(0, 48)
        );

        tableHeader.setReorderingAllowed(false);

        // COLUMN WIDTHS
        table.getColumnModel()
            .getColumn(0).setPreferredWidth(55);

        table.getColumnModel()
            .getColumn(1).setPreferredWidth(420);

        table.getColumnModel()
            .getColumn(2).setPreferredWidth(230);

        table.getColumnModel()
            .getColumn(3).setPreferredWidth(230);

        table.setAutoResizeMode(
            JTable.AUTO_RESIZE_OFF
        );

        // CELL ALIGNMENT
        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer();

        renderer.setVerticalAlignment(
            SwingConstants.CENTER
        );

        renderer.setBorder(
            BorderFactory.createEmptyBorder(
                5, 10, 5, 10
            )
        );

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel()
                .getColumn(i)
                .setCellRenderer(renderer);
        }

        // SCROLL PANE
        JScrollPane scrollPane =
            new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(225, 220, 200), 1
            )
        );

        scrollPane.getViewport().setBackground(CREAM);

        // TABLE CONTAINER
        JPanel tablePanel = new JPanel(
            new BorderLayout()
        );

        tablePanel.setBackground(CREAM);

        tablePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(235, 220, 190), 1
                ),
                BorderFactory.createEmptyBorder(
                    12, 12, 12, 12
                )
            )
        );

        tablePanel.add(
            scrollPane,
            BorderLayout.CENTER
        );

        // DELETE BUTTON
        JButton deleteButton =
            new JButton("DELETE SELECTED QUESTION");

        styleButton(deleteButton, PEACH);

        deleteButton.setPreferredSize(
            new Dimension(300, 55)
        );

        // FOOTER
        JLabel footer = new JLabel(
            "KEEP YOUR QUESTIONS FRESH!",
            SwingConstants.CENTER
        );

        footer.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        footer.setForeground(NAVY);

        JPanel bottomPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        bottomPanel.setOpaque(false);

        bottomPanel.add(
            deleteButton,
            BorderLayout.NORTH
        );

        bottomPanel.add(
            footer,
            BorderLayout.SOUTH
        );

        // DELETE ACTION
        deleteButton.addActionListener(e -> {

            int selectedRow =
                table.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select a question first!",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int id = (int) model.getValueAt(
                selectedRow, 0
            );

            int confirm =
                JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this question?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

            if (confirm == JOptionPane.YES_OPTION) {

                try {

                    dao.deleteQuestion(id);

                    JOptionPane.showMessageDialog(
                        this,
                        "Question deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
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

        // MAIN LAYOUT
        mainPanel.add(
            headerPanel,
            BorderLayout.NORTH
        );

        mainPanel.add(
            tablePanel,
            BorderLayout.CENTER
        );

        mainPanel.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        add(mainPanel);

        loadQuestions();
    }

    // BUTTON STYLING
    private void styleButton(
        JButton button, Color color
    ) {

        button.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        button.setBackground(color);

        button.setForeground(NAVY);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // LOAD QUESTIONS FROM DATABASE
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
