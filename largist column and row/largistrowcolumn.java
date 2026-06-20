public class LargestRowColumn {

    public static void main(String[] args) {

        int[][] matrix = new int[4][4];

        // fill matrix with random 0 or 1
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matrix[i][j] = (int)(Math.random() * 2);
            }
        }

        // print matrix
        System.out.println("Matrix:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // find largest row
        int maxRow = 0;
        int maxRowIndex = 0;

        for (int i = 0; i < 4; i++) {
            int count = 0;
            for (int j = 0; j < 4; j++) {
                if (matrix[i][j] == 1)
                    count++;
            }

            if (count > maxRow) {
                maxRow = count;
                maxRowIndex = i;
            }
        }

        // find largest column
        int maxCol = 0;
        int maxColIndex = 0;

        for (int j = 0; j < 4; j++) {
            int count = 0;
            for (int i = 0; i < 4; i++) {
                if (matrix[i][j] == 1)
                    count++;
            }

            if (count > maxCol) {
                maxCol = count;
                maxColIndex = j;
            }
        }

        System.out.println("Row with most 1s: " + maxRowIndex);
        System.out.println("Column with most 1s: " + maxColIndex);
    }
}