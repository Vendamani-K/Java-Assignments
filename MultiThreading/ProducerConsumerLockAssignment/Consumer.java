package MultiThreading.ProducerConsumerLockAssignment;

public class Consumer extends Thread {

    private SharedBuffer buffer;

    public Consumer(String name, SharedBuffer buffer) {
        super(name);
        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {

                buffer.consume();

                Thread.sleep(700);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(getName() + " interrupted!");
        }
    }
}
