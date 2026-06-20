public class SmallestIndex {

    public static int indexOfSmallest(int[] list) {
        int minIndex = 0;

        for (int i = 1; i < list.length; i++) {
            if (list[i] < list[minIndex]) {
                minIndex = i;
            }
        }

        return minIndex;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 9, 1, 1};

        System.out.println("Index of smallest element: " + indexOfSmallest(arr));
    }
}