package Day22;
// O(1)-->O(log n)-->O(root n)-->O(n )-->O(n log n)-->o(n square)-->O(n cube)-->O(2 power n)-->O(n!)-->O(n power n)
import java.util.Arrays;
public class Time_space {




        // 1. O(1) - Constant Time
        static void constantTime() {
            int a = 10;
            System.out.println(a);
        }

        // 2. O(n) - Linear Time
        static void linearTime(int n) {
            for (int i = 0; i < n; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // 3. O(n^2) - Quadratic Time
        static void quadraticTime(int n) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print("(" + i + "," + j + ") ");
                }
                System.out.println();
            }
        }

        // 4. O(log n) - Logarithmic Time
        static void logarithmicTime(int n) {
            while (n > 1) {
                n = n / 2;
                System.out.println(n);
            }
        }

        // 5. O(n log n) - Linearithmic Time
        static void linearithmicTime(int n) {
            for (int i = 0; i < n; i++) {
                for (int j = 1; j < n; j *= 2) {
                    System.out.println(i + " " + j);
                }
            }
        }

        // 6. O(n) Time, O(1) Auxiliary Space
        static int linearSearch(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) {
                    return i;
                }
            }
            return -1;
        }

        // 7. O(n) Space
        static int[] createArray(int n) {
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = i;
            }

            return arr;
        }

        // 8. O(n^2) Space
        static int[][] createMatrix(int n) {
            return new int[n][n];
        }

        // 9. O(n^2) Time, O(1) Auxiliary Space
        static void triangularLoop(int n) {
            for (int i = 0; i < n; i++) {
                for (int j = i; j < n; j++) {
                    System.out.println(i + " " + j);
                }
            }
        }

        // 10. O(n^3) Time, O(1) Auxiliary Space
        static void cubicTime(int n) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int k = 0; k < n; k++) {
                        System.out.println(i + j + k);
                    }
                }
            }
        }

        public static void main(String[] args) {

            int n = 5;

            System.out.println("Constant Time:");
            constantTime();

            System.out.println("\nLinear Time:");
            linearTime(n);

            System.out.println("\nQuadratic Time:");
            quadraticTime(n);

            System.out.println("\nLogarithmic Time:");
            logarithmicTime(32);

            System.out.println("\nLinearithmic Time:");
            linearithmicTime(n);

            System.out.println("\nLinear Search:");
            int[] arr = {10, 20, 30, 40, 50};
            System.out.println("Index: " + linearSearch(arr, 30));

            System.out.println("\nSpace Complexity:");
            System.out.println(Arrays.toString(createArray(n)));

            System.out.println("\nMatrix:");
            System.out.println(Arrays.deepToString(createMatrix(n)));

            System.out.println("\nTriangular Loop:");
            triangularLoop(n);

            System.out.println("\nCubic Time:");
            cubicTime(n);
        }
    }
