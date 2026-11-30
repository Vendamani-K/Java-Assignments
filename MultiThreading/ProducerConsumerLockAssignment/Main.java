package MultiThreading.ProducerConsumerLockAssignment;

public class Main {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        // Create two producers
        Producer producer1 =
                new Producer("Producer-1", buffer, 1);

        Producer producer2 =
                new Producer("Producer-2", buffer, 6);

        // Create two consumers
        Consumer consumer1 =
                new Consumer("Consumer-1", buffer);

        Consumer consumer2 =
                new Consumer("Consumer-2", buffer);

        // Start all threads
        producer1.start();
        producer2.start();

        consumer1.start();
        consumer2.start();

        // Wait for all threads to finish
        try {
            producer1.join();
            producer2.join();

            consumer1.join();
            consumer2.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Producer-Consumer process completed!");
    }
}