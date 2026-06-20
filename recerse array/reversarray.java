import java.util.Scanner;

public class ReverseArray {

    public static int[] reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return arr;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();
        }

        reverse(numbers);

        System.out.println("Reversed array:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        input.close();
    }
}