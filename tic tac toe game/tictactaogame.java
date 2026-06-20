import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static boolean checkWin(char p) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                (board[0][i] == p && board[1][i] == p && board[2][i] == p))
                return true;
        }

        return (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
               (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }

    public static boolean isFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char player = 'X';

        while (true) {
            printBoard();

            System.out.print("Player " + player + " enter row (0-2) and column (0-2): ");
            int r = input.nextInt();
            int c = input.nextInt();

            if (board[r][c] == ' ') {
                board[r][c] = player;

                if (checkWin(player)) {
                    printBoard();
                    System.out.println("Player " + player + " wins!");
                    break;
                }

                if (isFull()) {
                    printBoard();
                    System.out.println("It's a draw!");
                    break;
                }

                player = (player == 'X') ? 'O' : 'X';
            } else {
                System.out.println("Cell already used. Try again.");
            }
        }

        input.close();
    }
}