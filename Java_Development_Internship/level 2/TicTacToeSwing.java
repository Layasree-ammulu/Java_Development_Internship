import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeSwing extends JFrame implements ActionListener {

    private JButton[] buttons = new JButton[9];
    private char currentPlayer = 'X';
    private boolean gameOver = false;
    private JLabel statusLabel;

    public TicTacToeSwing() {
        setTitle("Tic Tac Toe - Java Swing");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Status label at the top
        statusLabel = new JLabel("Player X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(statusLabel, BorderLayout.NORTH);

        // 3x3 Grid for the board
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        add(panel, BorderLayout.CENTER);

        // Create buttons and add to panel
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        // Restart button
        JButton restartButton = new JButton("Restart Game");
        restartButton.setFont(new Font("Arial", Font.BOLD, 16));
        restartButton.addActionListener(e -> resetGame());
        add(restartButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (gameOver || !clicked.getText().equals("")) return;

        clicked.setText(String.valueOf(currentPlayer));

        if (checkWinner()) {
            statusLabel.setText("Player " + currentPlayer + " Wins!");
            JOptionPane.showMessageDialog(this, "Player " + currentPlayer + " Wins!");
            gameOver = true;
        } else if (isDraw()) {
            statusLabel.setText("It's a Draw!");
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            gameOver = true;
        } else {
            switchPlayer();
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        statusLabel.setText("Player " + currentPlayer + "'s Turn");
    }

    private boolean checkWinner() {
        int[][] wins = {
                {0,1,2}, {3,4,5}, {6,7,8}, // Rows
                {0,3,6}, {1,4,7}, {2,5,8}, // Columns
                {0,4,8}, {2,4,6}           // Diagonals
        };

        for (int[] combo : wins) {
            if (buttons[combo[0]].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[combo[1]].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[combo[2]].getText().equals(String.valueOf(currentPlayer))) {
                return true;
            }
        }
        return false;
    }

    private boolean isDraw() {
        for (JButton b : buttons) {
            if (b.getText().equals("")) return false;
        }
        return true;
    }

    private void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
        }
        currentPlayer = 'X';
        statusLabel.setText("Player X's Turn");
        gameOver = false;
    }

    public static void main(String[] args) {
        new TicTacToeSwing();
    }
}
