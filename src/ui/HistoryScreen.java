
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import dao.AnswerDAO;
import model.Answer;

public class HistoryScreen extends JFrame {

    private final Color SKY_BLUE = new Color(205, 239, 255);
    private final Color NAVY = new Color(48, 65, 105);
    private final Color TEAL = new Color(83, 190, 190);
    private final Color CREAM = new Color(255, 250, 235);
    private final Color PEACH = new Color(255, 173, 112);

    private JTable table;
    private DefaultTableModel model;
    private JLabel totalLabel;

    public HistoryScreen() {

        setTitle("PICK ONE! - Answer History");
        setSize(1100, 700);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(SKY_BLUE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        // HEADER
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("YOUR ANSWER HISTORY");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(NAVY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("All the choices you've made so far!");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitleLabel.setForeground(NAVY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // TABLE
        String[] columns = {
            "ID", "QUESTION", "SELECTED OPTION", "DATE & TIME"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setForeground(NAVY);
        table.setBackground(CREAM);
        table.setRowHeight(45);
        table.setSelectionBackground(new Color(205, 239, 255));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(220, 220, 210));
        table.setShowVerticalLines(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 15)
        );
        table.getTableHeader().setBackground(TEAL);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 48));
        table.getTableHeader().setReorderingAllowed(false);

        int[] widths = {60, 430, 250, 220};

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setVerticalAlignment(SwingConstants.CENTER);
        renderer.setBorder(
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        );

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(CREAM);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(CREAM);
        tablePanel.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // FOOTER
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setOpaque(false);

        totalLabel = new JLabel("TOTAL ANSWERS: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 17));
        totalLabel.setForeground(NAVY);

        JLabel footerMessage = new JLabel("EVERY PICK TELLS A STORY!");
        footerMessage.setFont(new Font("Arial", Font.BOLD, 15));
        footerMessage.setForeground(NAVY);
        footerMessage.setHorizontalAlignment(SwingConstants.RIGHT);

        footerPanel.add(totalLabel, BorderLayout.WEST);
        footerPanel.add(footerMessage, BorderLayout.EAST);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadHistory();

        setVisible(true);
    }

    private void loadHistory() {

        AnswerDAO dao = new AnswerDAO();
        ArrayList<Answer> answers = dao.getAllAnswers();

        model.setRowCount(0);

        for (Answer answer : answers) {
            model.addRow(new Object[] {
                answer.getId(),
                answer.getQuestionText(),
                answer.getSelectedOption(),
                answer.getAnsweredAt()
            });
        }

        totalLabel.setText("TOTAL ANSWERS: " + answers.size());

        if (answers.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "No answers yet! Play a game to build your history.",
                "PICK ONE!",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
