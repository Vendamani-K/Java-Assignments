package Concurrency.SynchronizationAssignment;

public class SharedCounter {

    private int count = 0;

    // Object-level synchronization
    private final Object lock = new Object();

    public void objectLevelIncrement() {

        synchronized (lock) {

            count++;

            System.out.println(
                Thread.currentThread().getName()
                + " Object-level count: " + count
            );
        }
    }

    // Method-level synchronization
    public synchronized void methodLevelIncrement() {

        count++;

        System.out.println(
            Thread.currentThread().getName()
            + " Method-level count: " + count
        );
    }

    public int getCount() {
        return count;
    }
}