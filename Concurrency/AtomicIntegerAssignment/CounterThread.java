package Concurrency.AtomicIntegerAssignment;

public class CounterThread extends Thread {

    private SharedCounter counter;

    public CounterThread(String name, SharedCounter counter) {
        super(name);
        this.counter = counter;
    }

    @Override
    public void run() {

        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }

        System.out.println(
            getName() + " completed its increments."
        );
    }
}
