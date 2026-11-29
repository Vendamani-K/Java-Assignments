package MultiThreading.ProducerConsumerWaitNotify;

public class SharedBuffer {

    private int item;
    private boolean available = false;

    // Producer puts an item into the buffer
    public synchronized void produce(int value)
            throws InterruptedException {

        while (available) {
            wait();
        }

        item = value;
        available = true;

        System.out.println("Produced: " + item);

        notify();
    }

    // Consumer takes an item from the buffer
    public synchronized int consume()
            throws InterruptedException {

        while (!available) {
            wait();
        }

        int value = item;
        available = false;

        System.out.println("Consumed: " + value);

        notify();

        return value;
    }
}