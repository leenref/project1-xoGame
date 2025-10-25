import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class guiGame {

    private JFrame frame;
    //2D array of buttons 3 rows and 3 columns
    private JButton[][] buttons = new JButton[3][3];

    private char[][] board = {
            {' ',' ',' '},
            {' ',' ',' '},
            {' ',' ',' '}
    };

    private int playerW = 0;
    private int compilerW = 0;
    private int round = 1;

    private JLabel statusLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new guiGame().createAndShowGUI());
    }

    private void createAndShowGUI() {
        frame = new JFrame("Tic Tac Toe Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 450);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.white);



        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        boardPanel.setBackground(Color.PINK);
        Font font = new Font("Arial", Font.BOLD, 40);

        // Create the buttons for the X or O placement
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton(Character.toString(board[i][j]));

                buttons[i][j].setFont(font);
                buttons[i][j].setBackground(Color.PINK);

                int row = i;
                int col = j;

                buttons[i][j].addActionListener(e -> playerMove(row, col));
                boardPanel.add(buttons[i][j]);
            }
        }

        statusLabel = new JLabel("Round " + round );
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(boardPanel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void playerMove(int row, int col) {
        if (board[row][col] == ' ') {


            placeMove(row, col, 'X');
            updateBoard();

            if (hasWon(board, 'X')) {
                playerW++;
                showRoundWinner("Player");
                return;
            }
            if (isBoardFull(board)) {
                showRoundWinner("Tie");
                return;
            }

            compilerTurn();
            updateBoard();

            if (hasWon(board, 'O')) {
                compilerW++;
                showRoundWinner("Compiler");
                return;
            }
            if (isBoardFull(board)) {
                showRoundWinner("Tie");

            }
        }
    }

    private void compilerTurn() {
        Random rand = new Random();

        int row, col;

        while (true) {
            int move = rand.nextInt(9) + 1;
            int[] pos = getPosition(move);
            row = pos[0];
            col = pos[1];

            if (isValidMove(row, col)) break;
        }
        placeMove(row, col, 'O');
    }

    private void showRoundWinner(String winner) {
        if (winner.equals("Tie")) {
            JOptionPane.showMessageDialog(frame, "Round " + round + ": is a tie");
        } else if(winner.equals("Player")){
            JOptionPane.showMessageDialog(frame,  " You win Round: " + round );
        }else{
            JOptionPane.showMessageDialog(frame,  " Compiler win Round: " + round );

        }

        if (playerW == 2) {
            JOptionPane.showMessageDialog(frame, "*** You are the WINER *** ");
            frame.dispose();

        } else if (compilerW == 2) {
            JOptionPane.showMessageDialog(frame, "You lost, compiler wins the match");
            frame.dispose();

        } else {
            round++;
            if (round > 3 && playerW == 1 && compilerW == 1) {
                JOptionPane.showMessageDialog(frame, "The match is a tie ");
                frame.dispose();

            } else {
                resetBoard();
                statusLabel.setText("Round " + round + " - Player's turn");
            }
        }
    }

    private void resetBoard() {
        char c = '1';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
                buttons[i][j].setText("");
            }
        }
    }

    private void updateBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                buttons[i][j].setText(Character.toString(board[i][j]));
            }
        }
    }

    private boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] != 'X' && board[i][j] != 'O') return false;

        return true;
    }

    private boolean hasWon(char[][] board, char s) {
        return (
                (board[0][0] == s && board[0][1] == s && board[0][2] == s) ||
                        (board[1][0] == s && board[1][1] == s && board[1][2] == s) ||
                        (board[2][0] == s && board[2][1] == s && board[2][2] == s) ||
                        (board[0][0] == s && board[1][0] == s && board[2][0] == s) ||
                        (board[0][1] == s && board[1][1] == s && board[2][1] == s) ||
                        (board[0][2] == s && board[1][2] == s && board[2][2] == s) ||
                        (board[0][0] == s && board[1][1] == s && board[2][2] == s) ||
                        (board[0][2] == s && board[1][1] == s && board[2][0] == s)
        );
    }

    private boolean isValidMove(int row, int col) {
        return board[row][col] != 'X' && board[row][col] != 'O';
    }

    //s is X or O
    private void placeMove(int row, int col, char s) {
        board[row][col] = s;
    }

    private int[] getPosition(int pos) {
        switch (pos) {
            case 1: return new int[]{0,0};
            case 2: return new int[]{0,1};
            case 3: return new int[]{0,2};
            case 4: return new int[]{1,0};
            case 5: return new int[]{1,1};
            case 6: return new int[]{1,2};
            case 7: return new int[]{2,0};
            case 8: return new int[]{2,1};
            case 9: return new int[]{2,2};
        }
        return null;
    }
}
