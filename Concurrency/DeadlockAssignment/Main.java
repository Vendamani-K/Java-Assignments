package Concurrency.DeadlockAssignment;

public class Main {

    public static void main(String[] args) {

        System.out.println("Starting Deadlock Demonstration...");

        // Create the deadlock
        DeadlockDemo.createDeadlock();

        // Detect the deadlock
        DeadlockDetector.detectDeadlock();

        System.out.println("\nDeadlock detection completed!");
    }
}
