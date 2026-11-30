
package Concurrency.ClassObjectLockAssignment;

public class Main {

    public static void main(String[] args) {

        LockDemo obj1 = new LockDemo();
        LockDemo obj2 = new LockDemo();

        // Object-level locking demonstration
        System.out.println("OBJECT-LEVEL LOCKING");

        Thread t1 = new Thread(() -> {
            obj1.objectLevelLock();
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            obj2.objectLevelLock();
        }, "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nCLASS-LEVEL LOCKING");

        // Class-level locking demonstration
        Thread t3 = new Thread(() -> {
            LockDemo.classLevelLock();
        }, "Thread-3");

        Thread t4 = new Thread(() -> {
            LockDemo.classLevelLock();
        }, "Thread-4");

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nProgram completed!");
    }
}
