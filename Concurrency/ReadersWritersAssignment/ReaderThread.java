

package Concurrency.ReadersWritersAssignment;

public class ReaderThread extends Thread {

    private SharedResource resource;

    public ReaderThread(String name, SharedResource resource) {
        super(name);
        this.resource = resource;
    }

    @Override
    public void run() {

        try {
            for (int i = 1; i <= 2; i++) {
                resource.readData();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
