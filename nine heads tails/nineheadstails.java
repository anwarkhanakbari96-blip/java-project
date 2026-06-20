import java.util.Scanner;

public class NineHeadsTails {

    public static void printMatrix(int[][] m) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int sum(int[][] m) {
        int total = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                total += m[i][j];
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] coins = new int[3][3];

        System.out.println("Enter 3x3 matrix (0 for heads, 1 for tails):");

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                coins[i][j] = input.nextInt();

        printMatrix(coins);

        int total = sum(coins);

        if (total % 2 == 0)
            System.out.println("Even state");
        else
            System.out.println("Odd state");

        input.close();
    }
}