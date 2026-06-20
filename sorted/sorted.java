public class CheckSorted {

    public static boolean isSorted(int[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            if (list[i] > list[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        if (isSorted(arr))
            System.out.println("Array is sorted.");
        else
            System.out.println("Array is not sorted.");
    }
}