import java.util.Random;
import java.util.Scanner;

/* For Project 1, I implemented the game in two ways:
 1) In Main.java:
 I built the game as described in the documentation, including the extra credit feature.

2) In GuiGame.java:
I created a different version of the game using a graphical user interface (GUI).
*/

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int playerW = 0;
        int compilerW = 0;
        int round = 1;

        System.out.println("Enter 1 to play one round or 3 to play best of 3 rounds:");

        int totalRounds = 0;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("1")) {
                totalRounds = 1;

                break;
            } else if (input.equals("3")) {
                totalRounds = 3;

                break;
            } else {
                System.out.println("Invalid input, Enter (1) to play one round or (3) to play best of 3 rounds");
            }
        }

        while (round <= totalRounds) {
            System.out.println("\n*** Round " + round + " ***");
            char [][] board = {
                    {'1','2','3'},
                    {'4','5','6'},
                    {'7','8','9'}
            };

            board(board);

            // to start the first round
            String roundWinner = startPlay(board, scanner);

            if (roundWinner.equals("player")) {
                playerW++;
                System.out.println("Player wins Round: " + round);

            } else if (roundWinner.equals("compiler")) {
                compilerW++;
                System.out.println("Compiler wins Round: " + round);

            } else {
                System.out.println("Round " + round + ":it is a tie");
            }

            if (playerW == 2) {
                System.out.println("\n*** You are the WINER***");

                break;
            } else if (compilerW == 2) {

                System.out.println("\nYou lost, compiler wins the match ");
                break;
            }

            round++;
        }

        // if it is a tie
        if (round > totalRounds && playerW == 1 && compilerW == 1) {
            System.out.println("\nIt's a tie");
        }
    }

    // Handles one round of play
    private static String startPlay(char[][] board, Scanner scanner) {
        while (true) {

            playerTurn(board, scanner);

            if (hasWon(board, 'X')) {
                board(board);

                return "player";
            }
            if (isBoardFull(board)) {
                board(board);

                return "tie";
            }

            compilerTurn(board);
            if (hasWon(board, 'O')) {
                board(board);

                return "compiler";
            }
            if (isBoardFull(board)) {
                board(board);

                return "tie";
            }

            board(board);
        }
    }

    private static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {

                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }

        return true;
    }
    private static boolean hasWon(char[][] board, char s) {   //s is X or O
        return (
                (board[0][0] == s && board [0][1] == s && board [0][2] == s) ||
                        (board[1][0] == s && board [1][1] == s && board [1][2] == s) ||
                        (board[2][0] == s && board [2][1] == s && board [2][2] == s) ||
                        (board[0][0] == s && board [1][0] == s && board [2][0] == s) ||
                        (board[0][1] == s && board [1][1] == s && board [2][1] == s) ||
                        (board[0][2] == s && board [1][2] == s && board[2][2] == s) ||
                        (board[0][0] == s && board[1][1] == s && board[2][2] == s) ||
                        (board[0][2] == s && board[1][1] == s && board[2][0] == s)
        );
    }

    private static void compilerTurn(char[][] board) {
        Random rand = new Random();

        int compilerMove;

        while (true) {
            compilerMove = rand.nextInt(9) + 1;
            if (isValidMove(board, Integer.toString(compilerMove))) {
                break;
            }
        }
        System.out.println("Compiler chose " + compilerMove);
        placeMove(board, Integer.toString(compilerMove), 'O');
    }

    private static boolean isValidMove (char[][] board, String position) {
        switch(position) {
            case "1": return (board[0][0] == '1');
            case "2": return (board[0][1] == '2');
            case "3": return (board[0][2] == '3');
            case "4": return (board[1][0] == '4');
            case "5": return (board[1][1] == '5');
            case "6": return (board[1][2] == '6');
            case "7": return (board[2][0] == '7');
            case "8": return (board[2][1] == '8');
            case "9": return (board[2][2] == '9');
            default: return false;
        }
    }

    private static void playerTurn(char[][] board, Scanner scanner) {
        String userInput;

        while (true) {
            System.out.println("Enter position number to play (1-9)? ");
            userInput = scanner.nextLine();

            try {
                if (isValidMove(board, userInput)) {
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid move ");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            }
        }

        placeMove(board, userInput, 'X');
    }

    private static void placeMove(char[][] board, String position, char s) {
        switch(position) {
            case "1": board[0][0] = s;
                break;
            case "2": board[0][1] = s;
                break;
            case "3": board[0][2] = s;
                break;
            case "4": board[1][0] = s;
                break;
            case "5": board[1][1] = s;
                break;
            case "6": board[1][2] = s;
                break;
            case "7": board[2][0] = s;
                break;
            case "8": board[2][1] = s;
                break;
            case "9": board[2][2] = s;
                break;
        }
    }

    private static void board(char[][] board) {
        System.out.println("\n " + board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
    }
}
