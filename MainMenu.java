import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    public static int highestLevel = 1;

    public MainMenu() {
        setTitle("Maze Escape - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);

        // Set the background panel as the content pane
        setContentPane(new BackgroundPanel());
        setLayout(new BorderLayout());

        // Panel for buttons at the bottom
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // Transparent so background shows
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 20, 60));

        JButton startBtn = createHollowRedButton("Start Game");
        JButton scoreBtn = createHollowRedButton("Highest Score");
        JButton exitBtn = createHollowRedButton("Exit");

        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        buttonPanel.add(startBtn);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(scoreBtn);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        startBtn.addActionListener(_ -> {
            setVisible(false);
            new MazeGame(this);
        });
        scoreBtn.addActionListener(_ -> new HighScoreFrame());
        exitBtn.addActionListener(_ -> System.exit(0));

        setVisible(true);
    }

    // Background panel with logo.png
    class BackgroundPanel extends JPanel {
        private final Image bgImage = new ImageIcon("logo.png").getImage();

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Fill background white
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, getWidth(), getHeight());
            // Center and scale the image
            int iw = bgImage.getWidth(this);
            int ih = bgImage.getHeight(this);
            int pw = getWidth();
            int ph = getHeight();
            float scale = Math.min((float)pw/iw, (float)ph/ih) * 0.7f; // 70% of panel size
            int nw = (int)(iw * scale);
            int nh = (int)(ih * scale);
            int x = (pw - nw) / 2;
            int y = (ph - nh) / 4; // 1/4 from top
            g.drawImage(bgImage, x, y, nw, nh, this);
        }
    }

    // Hollow red button with white, capital text
    private JButton createHollowRedButton(String text) {
        JButton button = new JButton(text.toUpperCase());
        button.setFocusPainted(false);
        button.setFont(new Font("Verdana", Font.BOLD, 20));
        button.setForeground(Color.RED.darker());
        button.setBackground(new Color(90,60,10,0)); // Transparent
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(220, 20, 60), 3, true));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createLineBorder(new Color(255, 80, 80), 4, true));
                button.setFont(button.getFont().deriveFont(22f));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createLineBorder(new Color(220, 20, 60), 3, true));
                button.setFont(button.getFont().deriveFont(20f));
            }
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createLineBorder(new Color(139, 0, 0), 4, true));
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createLineBorder(new Color(255, 80, 80), 4, true));
            }
        });
        return button;
    }
}