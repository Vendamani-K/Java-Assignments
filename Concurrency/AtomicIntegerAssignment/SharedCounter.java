package Concurrency.AtomicIntegerAssignment;

import java.util.concurrent.atomic.AtomicInteger;

public class SharedCounter {

    private AtomicInteger count = new AtomicInteger(0);

    // Increment counter atomically
    public void increment() {
        count.incrementAndGet();
    }

    // Get current counter value
    public int getCount() {
        return count.get();
    }
}