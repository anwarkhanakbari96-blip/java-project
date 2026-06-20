import java.util.Scanner;

public class SortStudents {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        String[] names = new String[n];
        double[] scores = new double[n];

        // Input data
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name and score: ");
            names[i] = input.next();
            scores[i] = input.nextDouble();
        }

        // Sort (descending order by score)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (scores[j] < scores[j + 1]) {

                    double tempScore = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = tempScore;

                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;
                }
            }
        }

        // Output sorted list
        System.out.println("\nStudents in decreasing order of scores:");
        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " " + scores[i]);
        }

        input.close();
    }
}