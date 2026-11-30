
package Concurrency.BlockingQueueAssignment;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class SharedBuffer {

    private BlockingQueue<Integer> queue =
            new ArrayBlockingQueue<>(3);

    public void produce(int item) throws InterruptedException {

        queue.put(item);

        System.out.println(
            "Produced: " + item
            + " | Queue: " + queue
        );
    }

    public int consume() throws InterruptedException {

        int item = queue.take();

        System.out.println(
            "Consumed: " + item
            + " | Queue: " + queue
        );

        return item;
    }
}
