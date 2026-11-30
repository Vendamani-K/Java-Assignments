package Concurrency.SemaphoreAssignment;

import java.util.concurrent.Semaphore;

public class SharedResource {

    // Only 3 threads can access this resource at once
    private Semaphore semaphore = new Semaphore(3);

    public void accessResource() {

    boolean acquired = false;

    try {
        semaphore.acquire();
        acquired = true;

        System.out.println(
            Thread.currentThread().getName()
            + " is accessing the resource."
            + " Available permits: "
            + semaphore.availablePermits()
        );

        Thread.sleep(2000);

        System.out.println(
            Thread.currentThread().getName()
            + " has released the resource."
        );

    } catch (InterruptedException e) {

        Thread.currentThread().interrupt();

    } finally {

        if (acquired) {
            semaphore.release();
        }
    }
}
}
