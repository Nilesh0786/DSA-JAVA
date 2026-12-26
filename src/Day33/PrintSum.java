package Day33;

import java.util.ArrayList;
import java.util.List;

public class PrintSum {

    // Row-wise sum calculate karna
    // Time Complexity: O(m * n)
    static List<Integer> rowSums(int[][] arr) {

        // Ek empty ArrayList banayenge jisme har row ka sum store hoga
        List<Integer> result = new ArrayList<>();

        // m = total number of rows
        // n = total number of columns
        int m = arr.length;
        int n = arr[0].length;

        // Row-wise traversal start karenge
        for (int row = 0; row < m; row++) {

            // Jaise hi main kisi nayi row mein aaunga,
            // waise hi sum ko 0 kar dunga
            int sum = 0;

            // Current row ke saare columns traverse karenge
            for (int col = 0; col < n; col++) {

                // Current row aur column ki value access karenge
                int value = arr[row][col];

                // Current value ko sum mein add kar denge
                sum = sum + value;
            }

            // Jab saare columns traverse ho jayenge,
            // tab sum variable mein complete row ka sum ready hoga

            // Current row ka sum ArrayList mein add kar denge
            result.add(sum);
        }

        // Saari rows ka sum calculate hone ke baad
        // complete result return kar denge
        return result;
    }


    // Column-wise sum calculate karna
    // Time Complexity: O(m * n)
    static List<Integer> colSums(int[][] arr) {

        // Ek empty ArrayList banayenge jisme har column ka sum store hoga
        List<Integer> result = new ArrayList<>();

        // m = total number of rows
        // n = total number of columns
        int m = arr.length;
        int n = arr[0].length;

        // Column-wise traversal start karenge
        for (int col = 0; col < n; col++) {

            // Jaise hi kisi naye column mein aayenge,
            // sum ko 0 kar denge
            int sum = 0;

            // Current column ki saari rows traverse karenge
            for (int row = 0; row < m; row++) {

                // Current row aur column ki value access karenge
                int value = arr[row][col];

                // Current value ko sum mein add kar denge
                sum = sum + value;
            }

            // Complete column ka sum ArrayList mein add kar denge
            result.add(sum);
        }

        // Saare columns ka sum calculate hone ke baad result return karenge
        return result;
    }


    // 2D Array ko Wave Form mein print karna
    // Time Complexity: O(m * n)
    static void wave(int[][] arr) {

        // Har column ko ek-ek karke traverse karenge
        for (int col = 0; col < arr[0].length; col++) {

            // (col & 1) se check karenge ki column even hai ya odd

            if ((col & 1) == 1) {

                // Odd column
                // Bottom to Top traversal

                for (int row = arr.length - 1; row >= 0; row--) {

                    // Current element print karenge
                    System.out.print(arr[row][col] + " ");
                }

            } else {

                // Even column
                // Top to Bottom traversal

                for (int row = 0; row < arr.length; row++) {

                    // Current element print karenge
                    System.out.print(arr[row][col] + " ");
                }
            }
        }
    }


    // Transpose of a 2D Array
    // Time Complexity: O(m * n)
    static int[][] transpose(int[][] matrix) {

        // Agar matrix null ya empty hai toh empty matrix return karenge
        if (matrix == null || matrix.length == 0) {
            return new int[0][0];
        }

        // Original array ke dimensions
        int totalRows = matrix.length;
        int totalCols = matrix[0].length;

        // New array ke dimensions
        // Original rows = New columns
        // Original columns = New rows
        int newTotalRows = totalCols;
        int newTotalCols = totalRows;

        // New transpose matrix create karenge
        int[][] ans = new int[newTotalRows][newTotalCols];

        // Original matrix ko traverse karenge
        for (int row = 0; row < totalRows; row++) {

            for (int col = 0; col < totalCols; col++) {

                // Row aur column ki position interchange kar denge
                // Original arr[row][col]
                // New matrix ans[col][row]
                ans[col][row] = matrix[row][col];
            }
        }

        // Transpose matrix return kar denge
        return ans;
    }


    public static void main(String[] args) {

        // 2D Array initialize kiya
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Row sums method call
        System.out.println("Row Sums: " + rowSums(arr));

        // Column sums method call
        System.out.println("Column Sums: " + colSums(arr));

        // Wave method call
        System.out.print("Wave: ");
        wave(arr);

        System.out.println();

        // Transpose method call
         int[][] result = transpose(arr);

        // Transpose matrix print karenge
         for (int[] row : result) {
             for (int value : row) {
                 System.out.print(value + " ");
             }
             System.out.println();
         }
    }
}