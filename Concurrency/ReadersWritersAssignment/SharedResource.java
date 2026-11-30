
package Concurrency.ReadersWritersAssignment;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedResource {

    private int data = 0;

    private final ReentrantReadWriteLock lock =
            new ReentrantReadWriteLock(true);

    // Multiple readers can access this method simultaneously
    public void readData() throws InterruptedException {

        lock.readLock().lock();

        try {
            System.out.println(
                Thread.currentThread().getName()
                + " is reading: " + data
            );

            Thread.sleep(1000);

            System.out.println(
                Thread.currentThread().getName()
                + " finished reading."
            );

        } finally {
            lock.readLock().unlock();
        }
    }

    // Only one writer can access this method at a time
    public void writeData(int value) throws InterruptedException {

        lock.writeLock().lock();

        try {
            System.out.println(
                Thread.currentThread().getName()
                + " is writing: " + value
            );

            Thread.sleep(1000);

            data = value;

            System.out.println(
                Thread.currentThread().getName()
                + " finished writing."
            );

        } finally {
            lock.writeLock().unlock();
        }
    }
}
