
package Concurrency.ReadersWritersAssignment;

public class WriterThread extends Thread {

    private SharedResource resource;
    private int value;

    public WriterThread(String name, SharedResource resource, int value) {
        super(name);
        this.resource = resource;
        this.value = value;
    }

    @Override
    public void run() {

        try {
            resource.writeData(value);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
