import java.util.Scanner;

public class ExploreMatrix {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = input.nextInt();

        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = (int)(Math.random() * 2);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(m[i][j] + " ");
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            boolean same = true;
            for (int j = 1; j < n; j++) {
                if (m[i][j] != m[i][0]) {
                    same = false;
                    break;
                }
            }
            if (same)
                System.out.println("All " + m[i][0] + "s on row " + i);
        }

        for (int j = 0; j < n; j++) {
            boolean same = true;
            for (int i = 1; i < n; i++) {
                if (m[i][j] != m[0][j]) {
                    same = false;
                    break;
                }
            }
            if (same)
                System.out.println("All " + m[0][j] + "s on column " + j);
        }

        boolean same = true;
        for (int i = 1; i < n; i++) {
            if (m[i][i] != m[0][0]) {
                same = false;
                break;
            }
        }
        if (same)
            System.out.println("All " + m[0][0] + "s on major diagonal");

        same = true;
        for (int i = 1; i < n; i++) {
            if (m[i][n - i - 1] != m[0][n - 1]) {
                same = false;
                break;
            }
        }
        if (same)
            System.out.println("All " + m[0][n - 1] + "s on sub-diagonal");

        input.close();
    }
}