import java.util.Scanner;

public class WeeklyHours {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int employees = 8;
        int days = 7;

        int[][] hours = new int[employees][days];
        int[] total = new int[employees];

        // Input hours
        System.out.println("Enter weekly hours for 8 employees (7 days each):");
        for (int i = 0; i < employees; i++) {
            for (int j = 0; j < days; j++) {
                hours[i][j] = input.nextInt();
                total[i] += hours[i][j];
            }
        }

        // Sort employees by total hours (descending)
        for (int i = 0; i < employees - 1; i++) {
            for (int j = 0; j < employees - 1 - i; j++) {
                if (total[j] < total[j + 1]) {

                    // swap totals
                    int temp = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = temp;

                    // swap rows (hours)
                    int[] tempRow = hours[j];
                    hours[j] = hours[j + 1];
                    hours[j + 1] = tempRow;
                }
            }
        }

        // Display result
        System.out.println("\nEmployees sorted by total hours:");
        for (int i = 0; i < employees; i++) {
            int sum = 0;
            for (int j = 0; j < days; j++) {
                sum += hours[i][j];
            }

            System.out.println("Employee " + i + " Total Hours: " + sum);
        }

        input.close();
    }
}