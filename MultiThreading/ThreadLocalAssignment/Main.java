package MultiThreading.ThreadLocalAssignment;

public class Main {

    public static void main(String[] args) {

        WorkerThread thread1 =
                new WorkerThread("Thread-1", "User-A");

        WorkerThread thread2 =
                new WorkerThread("Thread-2", "User-B");

        WorkerThread thread3 =
                new WorkerThread("Thread-3", "User-C");

        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All threads completed!");
    }
}