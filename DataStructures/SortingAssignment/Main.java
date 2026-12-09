package DataStructures.SortingAssignment;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Usage: java Main BUBBLE 10 20 30");
            return;
        }

        // Get sorting algorithm
        String algorithm = args[0].toUpperCase();

        // Store integer values
        List<Integer> numbers = new ArrayList<>();

        // Read arguments and ignore strings
        for (int i = 1; i < args.length; i++) {

            try {
                int number = Integer.parseInt(args[i]);
                numbers.add(number);
            }
            catch (NumberFormatException e) {
                System.out.println("Ignoring invalid value: " + args[i]);
            }
        }

        System.out.println("Selected Algorithm: " + algorithm);
        System.out.println("Numbers: " + numbers);
    }
}