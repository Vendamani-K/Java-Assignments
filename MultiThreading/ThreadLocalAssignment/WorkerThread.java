package MultiThreading.ThreadLocalAssignment;

public class WorkerThread extends Thread {

    private String value;

    public WorkerThread(String name, String value) {
        super(name);
        this.value = value;
    }

    @Override
    public void run() {

        // Store a unique value for this thread
        ThreadLocalData.setData(value);

        System.out.println(
            getName() + " stored: " +
            ThreadLocalData.getData()
        );

        // Simulate some work
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Retrieve the thread's own value
        System.out.println(
            getName() + " retrieved: " +
            ThreadLocalData.getData()
        );

        // Remove the value after completing work
        ThreadLocalData.removeData();
    }
}