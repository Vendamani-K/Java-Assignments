package Concurrency.ClassObjectLockAssignment;

public class LockDemo {

    // Object-level locking
    public synchronized void objectLevelLock() {

        System.out.println(
            Thread.currentThread().getName()
            + " acquired object-level lock"
        );

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            Thread.currentThread().getName()
            + " released object-level lock"
        );
    }

    // Class-level locking
    public static synchronized void classLevelLock() {

        System.out.println(
            Thread.currentThread().getName()
            + " acquired class-level lock"
        );

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
            Thread.currentThread().getName()
            + " released class-level lock"
        );
    }
}