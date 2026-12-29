
package Day34;

import java.util.ArrayList;
import java.util.List;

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

    // Spiral Order Traversal
    static List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> result = new ArrayList<>();

        int startingRow = 0;
        int endingRow = m - 1;
        int startingCol = 0;
        int endCol = n - 1;

        while (startingRow <= endingRow &&
                startingCol <= endCol) {

            // Row wise: Left to Right
            for (int col = startingCol; col <= endCol; col++) {
                result.add(matrix[startingRow][col]);
            }
            startingRow++;

            // Column wise: Top to Bottom
            for (int row = startingRow; row <= endingRow; row++) {
                result.add(matrix[row][endCol]);
            }
            endCol--;

            // Row wise: Right to Left
            if (startingRow <= endingRow) {

                for (int col = endCol; col >= startingCol; col--) {
                    result.add(matrix[endingRow][col]);
                }
                endingRow--;
            }

            // Column wise: Bottom to Top
            if (startingCol <= endCol) {

                for (int row = endingRow; row >= startingRow; row--) {
                    result.add(matrix[row][startingCol]);
                }
                startingCol++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        System.out.println("\n90 Degree Clockwise Rotation:");
        rotate90Clockwise(matrix);
        printMatrix(matrix);

        // Spiral Order Traversal
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("\nSpiral Order:");
        System.out.println(spiralOrder(arr));
    }
}
