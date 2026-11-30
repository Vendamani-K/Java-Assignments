package MultiThreading.ProducerConsumerLockAssignment;

public class Producer extends Thread {

    private SharedBuffer buffer;
    private int startValue;

    public Producer(String name, SharedBuffer buffer, int startValue) {
        super(name);
        this.buffer = buffer;
        this.startValue = startValue;
    }

    @Override
    public void run() {

        try {
            for (int i = startValue; i < startValue + 5; i++) {

                buffer.produce(i);

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(getName() + " interrupted!");
        }
    }
}