
package Day35;

public class SortingAlgotrithms {

    // 1. BUBBLE SORT
    static void bubbleSort(int arr[]) {

        int n = arr.length;

        // Outer loop controls the number of passes
        for (int i = 0; i < n - 1; i++) {

            // Inner loop compares adjacent elements
            // Har pass ke baad last element apni correct position par aa jata hai
            for (int j = 0; j < n - i - 1; j++) {

                // For ascending order
                if (arr[j] > arr[j + 1]) {

                    // Now we do the swapping of elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    // 2. SELECTION SORT
    static void selectionSort(int arr[]) {

        int n = arr.length;

        // Outer loop selects the position where minimum element will be placed
        for (int i = 0; i < n - 1; i++) {

            // Assume current index has the minimum element
            int minIndex = i;

            // Find the minimum element in the remaining unsorted array
            for (int j = i + 1; j < n; j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Now we do the swapping of elements
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }


    // 3. INSERTION SORT
    static void insertionSort(int arr[]) {

        int n = arr.length;

        // Start from index 1 because first element is already considered sorted
        for (int i = 1; i < n; i++) {

            // Store the current element
            int currValue = arr[i];

            // Previous index
            int prev = i - 1;

            // Shifting
            // Jab tak previous element current value se bada hai
            // tab tak elements ko right side shift karte rahenge
            while (prev >= 0 && currValue < arr[prev]) {

                arr[prev + 1] = arr[prev];
                prev--;
            }

            // Ab humare paas khaali jagah aa chuki hai
            // Place the current value at its correct position
            arr[prev + 1] = currValue;
        }
    }


    // PRINT ARRAY
    static void printArray(int arr[]) {

        for (int k : arr) {
            System.out.print(k + " ");
        }

        System.out.println();
    }


    // MAIN METHOD
    public static void main(String[] args) {

        int arr[] = {4, 5, 8, 1, 3, 7};

        // Bubble Sort
        System.out.print("Bubble Sort: ");
        bubbleSort(arr);
        printArray(arr);


        // Original array ko dobara initialize kar rahe hain
        int arr2[] = {4, 5, 8, 1, 3, 7};

        // Selection Sort
        System.out.print("Selection Sort: ");
        selectionSort(arr2);
        printArray(arr2);


        // Original array ko dobara initialize kar rahe hain
        int arr3[] = {4, 5, 8, 1, 3, 7};

        // Insertion Sort
        System.out.print("Insertion Sort: ");
        insertionSort(arr3);
        printArray(arr3);
    }
}
