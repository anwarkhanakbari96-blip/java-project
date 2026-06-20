import java.util.Scanner;

public class BeanMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of balls: ");
        int balls = input.nextInt();

        System.out.print("Enter the number of slots: ");
        int slots = input.nextInt();

        int[] count = new int[slots];

        // Drop each ball
        for (int i = 0; i < balls; i++) {
            int position = 0;

            // Simulate ball path
            for (int j = 0; j < slots - 1; j++) {
                if (Math.random() < 0.5) {
                    System.out.print("L");
                } else {
                    System.out.print("R");
                    position++;
                }
            }

            count[position]++;
            System.out.println();
        }

        // Display the number of balls in each slot
        System.out.println("\nBalls in slots:");
        for (int i = 0; i < slots; i++) {
            System.out.println("Slot " + i + ": " + count[i]);
        }

        input.close();
    }
}