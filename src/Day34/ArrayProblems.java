
package Day34;

public class ArrayProblems {

    static void rotate90Clockwise(int[][] matrix) {

        // Step 1: Transpose of a matrix
        // Swap matrix[i][j] and matrix[j][i]

        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {

                // Swap matrix[i][j], matrix[j][i]
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse all rows of matrix
        // Har row par jaunga and usko reverse kar dunga

        for (int row = 0; row < matrix.length; row++) {

            int startCol = 0;
            int endCol = matrix.length - 1;

            while (startCol < endCol) {

                // Swap matrix[row][startCol] and matrix[row][endCol]
                int temp = matrix[row][startCol];
                matrix[row][startCol] = matrix[row][endCol];
                matrix[row][endCol] = temp;

                startCol++;
                endCol--;
            }
        }
    }

    // Print matrix
    static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3 },
                {4, 5, 6},
                {7, 8, 9}
        };

        rottate90Clockwise(matrix);
        printMatrix(matrix);
    }
}
