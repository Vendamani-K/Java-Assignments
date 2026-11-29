package MultiThreading.ProducerConsumerWaitNotify;

public class Consumer extends Thread {

    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {
                buffer.consume();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consumer interrupted!");
        }
    }
}