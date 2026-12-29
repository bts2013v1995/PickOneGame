
package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomeScreen extends JFrame {

    private final Color NAVY = new Color(52, 69, 104);
    private final Color BLUE = new Color(185, 229, 250);
    private final Color ORANGE = new Color(255, 173, 112);
    private final Color YELLOW = new Color(255, 232, 138);
    private final Color CREAM = new Color(255, 249, 232);

    public HomeScreen() {

        setTitle("PICK ONE! - Would You Rather?");
        setSize(760, 650);
        setMinimumSize(new Dimension(650, 580));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BLUE);

        // HEADER
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(new GradientPaint(
                    0, 0, new Color(170, 222, 250),
                    0, getHeight(), new Color(220, 245, 255)
                ));

                g2.fillRect(0, 0, getWidth(), getHeight());

                // Sun
                g2.setColor(YELLOW);
                g2.fillOval(getWidth() / 2 - 40, 15, 80, 80);

                // Sun face
                g2.setColor(NAVY);
                g2.fillOval(getWidth() / 2 - 15, 45, 5, 7);
                g2.fillOval(getWidth() / 2 + 10, 45, 5, 7);
                g2.drawArc(getWidth() / 2 - 10, 55, 20, 12, 180, 180);

                // Clouds
                drawCloud(g2, 65, 35);
                drawCloud(g2, getWidth() - 155, 65);

                g2.dispose();
            }

            private void drawCloud(Graphics2D g, int x, int y) {
                g.setColor(Color.WHITE);
                g.fillOval(x, y + 15, 65, 35);
                g.fillOval(x + 20, y, 55, 50);
                g.fillOval(x + 45, y + 15, 65, 35);
            }
        };

        header.setPreferredSize(new Dimension(760, 230));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("PICK ONE!");
        title.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 48));
        title.setForeground(new Color(55, 79, 120));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Would You Rather?");
        subtitle.setFont(new Font("Arial", Font.BOLD, 23));
        subtitle.setForeground(NAVY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(105));
        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(
            buttonPanel, BoxLayout.Y_AXIS
        ));
        buttonPanel.setBackground(new Color(220, 245, 255));

        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 100, 30, 100)
        );

        JButton playButton = new RoundedButton(
            "PLAY GAME  →", ORANGE
        );

        JButton addButton = new RoundedButton(
            "+  ADD QUESTIONS", YELLOW
        );

        JButton historyButton = new RoundedButton(
            "♡  ANSWER HISTORY", ORANGE
        );

        JButton manageButton = new RoundedButton(
            "MANAGE QUESTIONS", YELLOW
        );

        JButton exitButton = new RoundedButton(
            "EXIT", ORANGE
        );

        JButton[] buttons = {
            playButton, addButton,
            historyButton, manageButton, exitButton
        };

        for (JButton button : buttons) {
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setMaximumSize(new Dimension(460, 58));
            button.setPreferredSize(new Dimension(460, 58));

            buttonPanel.add(button);
            buttonPanel.add(Box.createVerticalStrut(13));
        }

        // BUTTON ACTIONS
        playButton.addActionListener(e -> {
            GameScreen game = new GameScreen();
            game.setVisible(true);
        });

        addButton.addActionListener(e -> {
            AddQuestionScreen screen = new AddQuestionScreen();
            screen.setVisible(true);
        });

        historyButton.addActionListener(e -> {
            HistoryScreen history = new HistoryScreen();
            history.setVisible(true);
        });

        manageButton.addActionListener(e -> {
            ManageQuestionsScreen screen =
                new ManageQuestionsScreen();
            screen.setVisible(true);
        });

        exitButton.addActionListener(e -> System.exit(0));

        main.add(header, BorderLayout.NORTH);
        main.add(buttonPanel, BorderLayout.CENTER);

        add(main);
    }

    // CUSTOM ROUNDED BUTTON
    class RoundedButton extends JButton {

        private Color normalColor;
        private boolean hovered = false;

        public RoundedButton(String text, Color color) {
            super(text);

            normalColor = color;

            setFont(new Font("Arial", Font.BOLD, 17));
            setForeground(NAVY);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Shadow
            g2.setColor(new Color(52, 69, 104, 35));
            g2.fillRoundRect(
                3, 5, getWidth() - 6,
                getHeight() - 6, 25, 25
            );

            // Button background
            g2.setColor(hovered
                ? normalColor.darker()
                : normalColor);

            g2.fillRoundRect(
                0, 0, getWidth() - 6,
                getHeight() - 7, 25, 25
            );

            // Button text
            g2.setFont(getFont());
            g2.setColor(NAVY);

            FontMetrics fm = g2.getFontMetrics();

            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() - fm.getHeight()) / 2
                    + fm.getAscent();

            g2.drawString(getText(), x, y);

            g2.dispose();
        }
    }
}
