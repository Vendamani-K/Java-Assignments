package Concurrency.SemaphoreAssignment;

public class WorkerThread extends Thread {

    private SharedResource resource;

    public WorkerThread(String name, SharedResource resource) {
        super(name);
        this.resource = resource;
    }

    @Override
    public void run() {

        resource.accessResource();

    }
}
