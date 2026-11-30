package Concurrency.DeadlockAssignment;

import java.util.concurrent.locks.ReentrantLock;

public class DeadlockDemo {

    public static ReentrantLock lockA = new ReentrantLock();
    public static ReentrantLock lockB = new ReentrantLock();

    public static void createDeadlock() {

        Thread t1 = new Thread(() -> {

            lockA.lock();

            try {
                System.out.println("Thread-1 acquired Lock A");

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Thread-1 waiting for Lock B");

                lockB.lock();

                try {
                    System.out.println("Thread-1 acquired Lock B");
                } finally {
                    lockB.unlock();
                }

            } finally {
                lockA.unlock();
            }

        }, "Thread-1");


        Thread t2 = new Thread(() -> {

            lockB.lock();

            try {
                System.out.println("Thread-2 acquired Lock B");

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Thread-2 waiting for Lock A");

                lockA.lock();

                try {
                    System.out.println("Thread-2 acquired Lock A");
                } finally {
                    lockA.unlock();
                }

            } finally {
                lockB.unlock();
            }

        }, "Thread-2");

        t1.start();
        t2.start();
    }
}