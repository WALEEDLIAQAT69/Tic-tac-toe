import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class Tic {
    int borderwidth = 600;
    int borderHeight = 650;

    JFrame frame = new JFrame("Tic Tac Toe");
    JLabel textlable, scoreLabel;
    JPanel textPanel, boardPanel, controlPanel;
    String playerX = "X";
    String playerO = "O";
    String currentplayer = playerX;
    boolean gameover = false;
    JButton[][] board = new JButton[3][3];
    int turns = 0;
    int scoreX = 0;
    int scoreO = 0;

    Tic() {
        textPanel = new JPanel();
        textPanel.setLayout(new BorderLayout());
        textPanel.setBackground(new Color(30, 30, 30));

        // FIX 6: Start label shows whose turn it is
        textlable = new JLabel("X's turn.");
        textlable.setForeground(Color.white);
        textlable.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        textlable.setOpaque(false);
        textlable.setHorizontalAlignment(JLabel.CENTER);

        scoreLabel = new JLabel("Score - X: 0 | O: 0");
        scoreLabel.setForeground(Color.lightGray);
        scoreLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        scoreLabel.setOpaque(false);
        scoreLabel.setHorizontalAlignment(JLabel.CENTER);

        textPanel.add(scoreLabel, BorderLayout.SOUTH);
        textPanel.add(textlable, BorderLayout.NORTH);

        boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(new Color(50, 50, 50));

        frame.setVisible(true);
        frame.setSize(borderwidth, borderHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(30, 30, 30));
        frame.add(textPanel, BorderLayout.NORTH);
        frame.add(boardPanel, BorderLayout.CENTER);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(new Color(70, 70, 70));
                tile.setFocusable(false);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Segoe UI", Font.BOLD, 80));
                tile.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (gameover) { return; }
                        JButton tile = (JButton) e.getSource();

                        if (tile.getText().equals("")) {
                            tile.setText(currentplayer);
                            turns++;
                            checkwinner();
                            if (!gameover) {
                                currentplayer = currentplayer.equals(playerX) ? playerO : playerX;
                                textlable.setText(currentplayer + "'s turn.");
                            }
                        }
                    }
                });
            }
        }

        controlPanel = new JPanel();
        controlPanel.setBackground(new Color(40, 40, 40));
        JButton resetButton = new JButton("Reset Game");
        resetButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        resetButton.setBackground(new Color(100, 149, 237));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.addActionListener(e -> resetGame());
        controlPanel.add(resetButton);
        frame.add(controlPanel, BorderLayout.SOUTH);
    }

    void checkwinner() {
        // Check rows
        for (int r = 0; r < 3; r++) {
            if (board[r][0].getText().equals("")) continue;
            if (board[r][0].getText().equals(board[r][1].getText()) &&
                board[r][1].getText().equals(board[r][2].getText())) {
                 gameover = true;   

                for (int i = 0; i < 3; i++) setWinner(board[r][i]);
                updateScore();
                gameover = true;
                return;
            }
        }

        // Check columns
        for (int c = 0; c < 3; c++) {
            if (board[0][c].getText().equals("")) continue;
            if (board[0][c].getText().equals(board[1][c].getText()) &&
                board[1][c].getText().equals(board[2][c].getText())) {
                 gameover = true;   
                for (int i = 0; i < 3; i++) setWinner(board[i][c]);
                updateScore();
                gameover = true;
                return;
            }
        }

        // Check main diagonal
        if (!board[0][0].getText().equals("") &&
            board[0][0].getText().equals(board[1][1].getText()) &&
            board[1][1].getText().equals(board[2][2].getText())) {
                 gameover = true;   

            for (int i = 0; i < 3; i++) setWinner(board[i][i]);
            updateScore();
            gameover = true;
            return;
        }

        if (!board[0][2].getText().equals("") &&
            board[0][2].getText().equals(board[1][1].getText()) &&
            board[1][1].getText().equals(board[2][0].getText())) {
                 gameover = true;   

            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            updateScore();
            gameover = true;
            return;
        }

        // Check tie
        if (turns == 9 && !gameover) {
                  gameover = true;
            for (int r = 0; r < 3; r++)
                for (int c = 0; c < 3; c++)
                    settie(board[r][c]);
        }
    }

    void setWinner(JButton tile) {
        tile.setForeground(Color.green);
        tile.setBackground(Color.LIGHT_GRAY);
        textlable.setText(currentplayer + " is the winner!");
    }

    void settie(JButton tile) {
        tile.setBackground(Color.gray);
        tile.setForeground(Color.orange);
        textlable.setText("It's a tie!");
    }
    void updateScore() {
        if (currentplayer.equals(playerX)) scoreX++;
        else scoreO++;
        scoreLabel.setText("Score - X: " + scoreX + " | O: " + scoreO);
    }

    void resetGame() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setForeground(Color.WHITE);
                board[r][c].setBackground(new Color(70, 70, 70));
            }
        }
        currentplayer = playerX;
        turns = 0;
        gameover = false;
        textlable.setText("X's turn.");
    }
}

public class main {
    public static void main(String[] args) {
        new Tic();
    }
}