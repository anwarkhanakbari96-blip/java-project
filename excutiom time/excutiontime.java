import java.util.Arrays;

public class SearchTimeTest {

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = new int[100000];

        // fill array
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random() * 100000);
        }

        int key = arr[(int)(Math.random() * arr.length)];

        // ---- Linear Search Timing ----
        long start = System.currentTimeMillis();
        linearSearch(arr, key);
        long end = System.currentTimeMillis();

        System.out.println("Linear Search Time: " + (end - start) + " ms");

        // ---- Sort array for Binary Search ----
        Arrays.sort(arr);

        // ---- Binary Search Timing ----
        start = System.currentTimeMillis();
        binarySearch(arr, key);
        end = System.currentTimeMillis();

        System.out.println("Binary Search Time: " + (end - start) + " ms");
    }
}