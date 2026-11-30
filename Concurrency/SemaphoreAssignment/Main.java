package Concurrency.SemaphoreAssignment;

public class Main {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        // Create 6 worker threads
        WorkerThread[] workers = new WorkerThread[6];

        for (int i = 0; i < workers.length; i++) {

            workers[i] = new WorkerThread(
                "Thread-" + (i + 1),
                resource
            );
        }

        // Start all threads
        for (WorkerThread worker : workers) {
            worker.start();
        }

        // Wait for all threads
        for (WorkerThread worker : workers) {

            try {
                worker.join();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("All threads completed!");
    }
}