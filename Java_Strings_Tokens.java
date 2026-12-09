import java.util.*;

public class Java_Strings_Tokens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().trim();
        s = s.replaceAll("^[^a-zA-Z]+", "");

        if (s.isEmpty()) {
            System.out.println(0);
        } else {
            String[] tokens = s.split("[^a-zA-Z]+");

            System.out.println(tokens.length);

            for (int i = 0; i < tokens.length; i++) {
                System.out.println(tokens[i]);
            }
        }

        sc.close();
    }
}

