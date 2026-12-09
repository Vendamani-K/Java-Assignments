public class Rotate
{
    public static void main(String args[])
    {
        int[] arr = {1,2,3,4,5};
        int k = 3;
        int n = arr.length;
        int[] result = new int[n];
        for(int i = 0; i < n; i++)
        {
            result[(i+k)%n] = arr[i];
        }
        System.out.print(java.util.Arrays.toString(result));
    }
}