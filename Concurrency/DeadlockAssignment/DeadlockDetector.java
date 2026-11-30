package Concurrency.DeadlockAssignment;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class DeadlockDetector {

    public static void detectDeadlock() {

        ThreadMXBean bean =
                ManagementFactory.getThreadMXBean();

        while (true) {

            long[] deadlockedThreads =
                    bean.findDeadlockedThreads();

            if (deadlockedThreads != null) {

                System.out.println("\nDEADLOCK DETECTED!");

                for (long id : deadlockedThreads) {

                    System.out.println(
                        "Deadlocked Thread ID: " + id
                    );

                    System.out.println(
                        "Thread Details: " +
                        bean.getThreadInfo(id)
                    );
                }

                return;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}