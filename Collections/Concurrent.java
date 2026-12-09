package Collections;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;

public class Concurrent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ConcurrentHashMap<String, Integer> wordCount =
                new ConcurrentHashMap<>();

        StringBuilder text = new StringBuilder();

        // Read multiple paragraphs
        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            if (line.isEmpty()) {
                break;
            }

            text.append(line).append(" ");
        }

        // Convert text into words
        String[] words = text.toString()
                             .toLowerCase()
                             .split("\\W+");

        // Count word frequency
        for (String word : words) {
            if (!word.isEmpty()) {
                wordCount.merge(word, 1, Integer::sum);
            }
        }

        // Print the result
        wordCount.forEach((word, count) ->
                System.out.println(word + " : " + count));

        sc.close();
    }
}
    
