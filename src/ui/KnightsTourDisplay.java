package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class KnightsTourDisplay extends JPanel {
    private int[][] board = new int[8][8];
    private int currentX = -1;
    private int currentY = -1;
    private JFrame frame;
    private JTextArea moveLog;
    private String[] moveHistory = new String[65];

    private JRadioButton openButton;
    private JRadioButton closedButton;
    private JButton startButton;

    public KnightsTourDisplay() {
        frame = new JFrame("Knight's Tour Simulator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 650);
        frame.setLayout(new BorderLayout());

        frame.add(this, BorderLayout.CENTER);

        moveLog = new JTextArea();
        moveLog.setEditable(false);
        moveLog.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(moveLog);
        scrollPane.setPreferredSize(new Dimension(200, 600));
        frame.add(scrollPane, BorderLayout.EAST);

        JPanel controlPanel = new JPanel();
        openButton = new JRadioButton("Open Tour", true);
        closedButton = new JRadioButton("Closed Tour");
        ButtonGroup group = new ButtonGroup();
        group.add(openButton);
        group.add(closedButton);

        startButton = new JButton("Start Simulation");

        controlPanel.add(openButton);
        controlPanel.add(closedButton);
        controlPanel.add(startButton);
        frame.add(controlPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public boolean isClosedMode() {
        return closedButton.isSelected();
    }

    public void addStartListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    public void setStartButtonEnabled(boolean enabled) {
        SwingUtilities.invokeLater(() -> startButton.setEnabled(enabled));
    }

    public void resetBoard() {
        this.board = new int[8][8];
        this.currentX = -1;
        this.currentY = -1;
        this.moveHistory = new String[65];
        SwingUtilities.invokeLater(() -> moveLog.setText(""));
        repaint();
    }

    public void updateBoard(int[][] board, int x, int y) {
        this.board = board;
        this.currentX = x;
        this.currentY = y;
        repaint();
    }

    private String getChessNotation(int x, int y) {
        char file = (char) ('a' + x);
        int rank = 8 - y;
        return "" + file + rank;
    }

    public void logMove(int moveNumber, int x, int y) {
        SwingUtilities.invokeLater(() -> {
            moveHistory[moveNumber] = "Move " + moveNumber + ": " + getChessNotation(x, y) + "\n";
            refreshLogDisplay(moveNumber);
        });
    }

    public void removeLog(int moveNumber) {
        SwingUtilities.invokeLater(() -> {
            moveHistory[moveNumber] = null;
            refreshLogDisplay(moveNumber - 1);
        });
    }

    private void refreshLogDisplay(int maxMove) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= maxMove; i++) {
            if (moveHistory[i] != null) {
                sb.append(moveHistory[i]);
            }
        }
        moveLog.setText(sb.toString());
    }

    public void printMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(frame, message);
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int tileSize = Math.min(getWidth(), getHeight()) / 8;

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                if ((x + y) % 2 == 0) g.setColor(Color.WHITE);
                else g.setColor(Color.LIGHT_GRAY);

                g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                g.setColor(Color.BLACK);
                g.drawRect(x * tileSize, y * tileSize, tileSize, tileSize);

                if (board[x][y] > 0) {
                    g.setColor(Color.DARK_GRAY);
                    g.setFont(new Font("Arial", Font.BOLD, 16));
                    g.drawString(String.valueOf(board[x][y]), (x * tileSize) + (tileSize / 3), (y * tileSize) + (tileSize / 2) + 5);
                }

                if (x == currentX && y == currentY) {
                    g.setColor(Color.RED);
                    g.fillOval((x * tileSize) + 10, (y * tileSize) + 10, tileSize - 20, tileSize - 20);
                }
            }
        }
    }
}