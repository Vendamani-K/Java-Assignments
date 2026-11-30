package Concurrency.SynchronizationAssignment;

public class Main {

    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        // Object-level synchronization
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.objectLevelIncrement();
            }
        }, "Thread-1");

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.objectLevelIncrement();
            }
        }, "Thread-2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            "Count after object-level synchronization: "
            + counter.getCount()
        );

        System.out.println("-------------------------");

        // Method-level synchronization
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.methodLevelIncrement();
            }
        }, "Thread-3");

        Thread thread4 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.methodLevelIncrement();
            }
        }, "Thread-4");

        thread3.start();
        thread4.start();

        try {
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            "Final count after method-level synchronization: "
            + counter.getCount()
        );
    }
}