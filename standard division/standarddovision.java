import java.util.Scanner;

public class StandardDeviation {

    public static double mean(double[] x) {
        double sum = 0;
        for (double v : x) {
            sum += v;
        }
        return sum / x.length;
    }

    public static double deviation(double[] x) {
        double mean = mean(x);
        double sum = 0;

        for (double v : x) {
            sum += Math.pow(v - mean, 2);
        }

        return Math.sqrt(sum / (x.length - 1));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextDouble();
        }

        System.out.println("Standard Deviation = " + deviation(numbers));

        input.close();
    }
}