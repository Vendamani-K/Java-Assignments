package DataStructures.SortingAssignment;



public class SortingService {

    public static long sort(int[] arr, String algorithm) {

        // Start measuring time
        long startTime = System.nanoTime();

        switch (algorithm.toUpperCase()) {

            case "BUBBLE":
                SortingAlgorithms.bubbleSort(arr);
                break;

            case "SELECTION":
                SortingAlgorithms.selectionSort(arr);
                break;

            case "QUICK":
                SortingAlgorithms.quickSort(arr, 0, arr.length - 1);
                break;

            case "MERGE":
                SortingAlgorithms.mergeSort(arr, 0, arr.length - 1);
                break;

            default:
                throw new IllegalArgumentException(
                    "Invalid sorting algorithm: " + algorithm
                );
        }

        // Stop measuring time
        long endTime = System.nanoTime();

        // Return execution time
        return endTime - startTime;
    }
}
