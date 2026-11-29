package MultiThreading.ProducerConsumerQueue;

import java.util.concurrent.BlockingQueue;

public class Consumer extends Thread {

    private BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {

                int item = queue.take();

                System.out.println("Consumed: " + item);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consumer interrupted!");
        }
    }
}