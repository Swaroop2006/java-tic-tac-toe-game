import java.util.Scanner;

/*
 * Command-Line Tic Tac Toe Game
 * --------------------------------
 * Two players play alternately.
 * Player 1 -> X
 * Player 2 -> O
 *
 * How to play:
 * - Enter row and column numbers (0, 1, or 2)
 * - Example: 0 1 means row 0, column 1
 */

public class TicTacToe {

    // 3x3 game board
    private static char[][] board = new char[3][3];
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("      WELCOME TO TIC TAC TOE     ");
        System.out.println("================================");
        System.out.println("Instructions:");
        System.out.println("1. The game is played on a 3x3 grid.");
        System.out.println("2. Player 1 uses 'X' and Player 2 uses 'O'.");
        System.out.println("3. Enter row and column numbers (0, 1, or 2).");
        System.out.println("   Example: 0 1");
        System.out.println();

        boolean playAgain;

        do {
            initializeBoard();
            playGame();
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");
            System.out.println();
        } while (playAgain);

        System.out.println("Thank you for playing Tic Tac Toe!");
    }

    // Initialize the board with empty spaces
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Main game logic
    private static void playGame() {
        char currentPlayer = 'X';
        boolean gameEnded = false;
        int moves = 0;

        while (!gameEnded) {
            displayBoard();
            playerMove(currentPlayer);
            moves++;

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (moves == 9) {
                displayBoard();
                System.out.println("The game is a draw!");
                gameEnded = true;
            } else {
                // Switch player
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Display the current board
    private static void displayBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    // Handle player move with input validation
    private static void playerMove(char player) {
        int row, col;

        while (true) {
            System.out.print("Player " + player + ", enter row and column: ");
            row = sc.nextInt();
            col = sc.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                if (board[row][col] == ' ') {
                    board[row][col] = player;
                    break;
                } else {
                    System.out.println("Cell already occupied. Try again.");
                }
            } else {
                System.out.println("Invalid input. Row and column must be between 0 and 2.");
            }
        }
    }

    // Check if the current player has won
    private static boolean checkWinner(char player) {

        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }
}
