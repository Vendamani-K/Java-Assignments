package Collections;
import java.util.*;

public class Desc {
    

    public static void main(String[] args) {

       
        Character[] ch = {'h', 'e', 'l', 'l', 'o'};

        Arrays.sort(ch, (a, b) -> b.compareTo(a));

        System.out.println(Arrays.toString(ch));

        
        List<String> list = new ArrayList<>(
            Arrays.asList("Apple", "Orange", "Banana", "Mango")
        );

        list.sort((a, b) -> b.compareTo(a));

        System.out.println(list);
    }
}

    

