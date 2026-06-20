public class RandomChooser {

    public static int getRandom(int start, int end, int exclude) {
        int num;

        do {
            num = (int)(Math.random() * (end - start + 1)) + start;
        } while (num == exclude);

        return num;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 10;
        int exclude = 5;

        int result = getRandom(start, end, exclude);

        System.out.println("Random number (excluding " + exclude + "): " + result);
    }
}