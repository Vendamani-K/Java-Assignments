import java.util.LinkedHashMap;

public class NonRepeatingCh {
    public static void main(String args[])
    {
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        String str = "sss";
        for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch:map.keySet())
        {
            if(map.get(ch)==1)
            {
                System.out.println("The first non repeating character is "+ch);
                return;
            }
        }
       System.out.println("No non repeating character found");
    }
}
