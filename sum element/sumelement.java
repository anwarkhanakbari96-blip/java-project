import java.util.Scanner;

public class ColumnSum {

    public static double sumColumn(double[][] m, int columnIndex) {
        double sum = 0;

        for (int i = 0; i < m.length; i++) {
            sum += m[i][columnIndex];
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] matrix = new double[3][4];

        System.out.println("Enter a 3x4 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matrix[i][j] = input.nextDouble();
            }
        }

        System.out.print("Enter column index (0-3): ");
        int col = input.nextInt();

        System.out.println("Sum of column " + col + " = " + sumColumn(matrix, col));

        input.close();
    }
}