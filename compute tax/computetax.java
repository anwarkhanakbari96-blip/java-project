import java.util.Scanner;

public class ComputeTax {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int SINGLE = 0;
        final int MARRIED_JOINT = 1;
        final int MARRIED_SEPARATE = 2;
        final int HEAD = 3;

        double[][] brackets = {
            {8350, 33950, 82250, 171550, 372950},
            {16700, 67900, 137050, 208850, 372950},
            {8350, 33950, 68525, 104425, 186475},
            {11950, 45500, 117450, 190200, 372950}
        };

        double[] rates = {0.10, 0.15, 0.25, 0.28, 0.33, 0.36};

        System.out.print("Enter filing status (0-3): ");
        int status = input.nextInt();

        System.out.print("Enter taxable income: ");
        double income = input.nextDouble();

        double tax = 0;

        if (income <= brackets[status][0])
            tax = income * rates[0];
        else {
            tax = brackets[status][0] * rates[0];

            for (int i = 1; i < 5; i++) {
                if (income > brackets[status][i])
                    tax += (brackets[status][i] - brackets[status][i - 1]) * rates[i];
                else {
                    tax += (income - brackets[status][i - 1]) * rates[i];
                    System.out.println("Tax = " + tax);
                    input.close();
                    return;
                }
            }

            tax += (income - brackets[status][4]) * rates[5];
        }

        System.out.println("Tax = " + tax);
        input.close();
    }
}