package Concurrency.DeadlockAssignment;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class DeadlockDemo {

    public static ReentrantLock lockA = new ReentrantLock();
    public static ReentrantLock lockB = new ReentrantLock();

    public static void createDeadlock() {

        Thread t1 = new Thread(() -> {
            acquireLocks(lockA, lockB);
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            acquireLocks(lockB, lockA);
        }, "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void acquireLocks(
            ReentrantLock first,
            ReentrantLock second) {

        while (!Thread.currentThread().isInterrupted()) {

            boolean firstLocked = false;
            boolean secondLocked = false;

            try {
                firstLocked =
                        first.tryLock(500, TimeUnit.MILLISECONDS);

                if (!firstLocked) {
                    continue;
                }

                System.out.println(
                    Thread.currentThread().getName()
                    + " acquired first lock"
                );

                Thread.sleep(200);

                secondLocked =
                        second.tryLock(500, TimeUnit.MILLISECONDS);

                if (!secondLocked) {

                    System.out.println(
                        Thread.currentThread().getName()
                        + " could not acquire second lock."
                        + " Releasing first lock and retrying."
                    );

                    continue;
                }

                System.out.println(
                    Thread.currentThread().getName()
                    + " acquired both locks!"
                );

                break;

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;

            } finally {

                if (secondLocked) {
                    second.unlock();
                }

                if (firstLocked) {
                    first.unlock();
                }
            }
        }
    }
}