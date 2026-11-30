package Concurrency.ForkJoinMergeSort;

import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {38, 12, 27, 43, 9, 31, 18, 25, 50, 7};

        ForkJoinPool pool = new ForkJoinPool();

        MergeSortTask task = new MergeSortTask(numbers);

        int[] sortedArray = pool.invoke(task);

        System.out.println(Arrays.toString(sortedArray));

        pool.shutdown();
    }
}