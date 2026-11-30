
package Concurrency.ReadersWritersAssignment;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        SharedResource resource = new SharedResource();

        ReaderThread reader1 =
                new ReaderThread("Reader-1", resource);

        ReaderThread reader2 =
                new ReaderThread("Reader-2", resource);

        ReaderThread reader3 =
                new ReaderThread("Reader-3", resource);

        WriterThread writer1 =
                new WriterThread("Writer-1", resource, 100);

        WriterThread writer2 =
                new WriterThread("Writer-2", resource, 200);

        reader1.start();
        reader2.start();
        writer1.start();
        reader3.start();
        writer2.start();

        reader1.join();
        reader2.join();
        reader3.join();
        writer1.join();
        writer2.join();

        System.out.println("All readers and writers completed!");
    }
}
