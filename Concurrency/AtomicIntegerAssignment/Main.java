package Concurrency.AtomicIntegerAssignment;

public class Main {

    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        // Create five threads
        CounterThread t1 = new CounterThread("Thread-1", counter);
        CounterThread t2 = new CounterThread("Thread-2", counter);
        CounterThread t3 = new CounterThread("Thread-3", counter);
        CounterThread t4 = new CounterThread("Thread-4", counter);
        CounterThread t5 = new CounterThread("Thread-5", counter);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Display final counter value
        System.out.println("\nFinal Counter Value: " + counter.getCount());

        System.out.println("Expected Counter Value: 5000");
    }
}