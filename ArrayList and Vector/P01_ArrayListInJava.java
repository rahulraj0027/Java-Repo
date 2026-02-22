import java.util.Scanner;
import java.util.ArrayList;
public class P01_ArrayListInJava
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(25);
        arr.add(37);
        arr.set(1, 77);
        System.out.println(arr.get(1));

        System.out.println(arr.capacity());
    }
}