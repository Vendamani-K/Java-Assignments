package MultiThreading.ProducerConsumerLockAssignment;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SharedBuffer {

    private Queue<Integer> buffer = new LinkedList<>();

    private final int capacity = 5;

    private final ReentrantLock lock = new ReentrantLock();

    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    // Producer adds items
    public void produce(int item) throws InterruptedException {

        lock.lock();

        try {
            while (buffer.size() == capacity) {
                System.out.println(
                    Thread.currentThread().getName()
                    + " waiting: Buffer is full"
                );

                notFull.await();
            }

            buffer.add(item);

            System.out.println(
                Thread.currentThread().getName()
                + " produced: " + item
                + " | Buffer: " + buffer
            );

            notEmpty.signalAll();

        } finally {
            lock.unlock();
        }
    }

    // Consumer removes items
    public int consume() throws InterruptedException {

        lock.lock();

        try {
            while (buffer.isEmpty()) {
                System.out.println(
                    Thread.currentThread().getName()
                    + " waiting: Buffer is empty"
                );

                notEmpty.await();
            }

            int item = buffer.poll();

            System.out.println(
                Thread.currentThread().getName()
                + " consumed: " + item
                + " | Buffer: " + buffer
            );

            notFull.signalAll();

            return item;

        } finally {
            lock.unlock();
        }
    }
}