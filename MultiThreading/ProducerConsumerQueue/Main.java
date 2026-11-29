package MultiThreading.ProducerConsumerQueue;

import java.util.concurrent.LinkedBlockingQueue;

public class Main {

    public static void main(String[] args) {

        // Create a queue with capacity 2
        LinkedBlockingQueue<Integer> queue =
                new LinkedBlockingQueue<>(2);

        Producer producer = new Producer(queue);
        Consumer consumer = new Consumer(queue);

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Producer-Consumer completed!");
    }
}