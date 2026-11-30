package Concurrency.ForkJoinMergeSort;

import java.util.Arrays;
import java.util.concurrent.RecursiveTask;

public class MergeSortTask extends RecursiveTask<int[]> {

    private int[] array;

    // Small arrays are sorted directly
    private static final int THRESHOLD = 2;

    public MergeSortTask(int[] array) {
        this.array = array;
    }

    @Override
    protected int[] compute() {

        // Base condition
        if (array.length <= THRESHOLD) {
            Arrays.sort(array);
            return array;
        }

        // Divide the array into two halves
        int middle = array.length / 2;

        int[] leftArray =
                Arrays.copyOfRange(array, 0, middle);

        int[] rightArray =
                Arrays.copyOfRange(array, middle, array.length);

        // Create subtasks
        MergeSortTask leftTask = new MergeSortTask(leftArray);
        MergeSortTask rightTask = new MergeSortTask(rightArray);

        // Execute both tasks
        leftTask.fork();

        int[] rightResult = rightTask.compute();

        int[] leftResult = leftTask.join();

        // Merge sorted results
        return merge(leftResult, rightResult);
    }

    // Merge two sorted arrays
    private int[] merge(int[] left, int[] right) {

        int[] result = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        // Copy remaining elements from left
        while (i < left.length) {
            result[k++] = left[i++];
        }

        // Copy remaining elements from right
        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }
}