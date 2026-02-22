import java.util.Vector;
import java.util.Collections;
import java.util.Scanner;
public class P04_StoringElementsAndDisplayUsingVector
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Vector<Integer> vec = new Vector <>();

        
        for(int i=0; i<10; i++)
            vec.add(i, sc.nextInt());
        
        Collections.sort(vec);
        
        for(int i=0; i<10; i++)
            System.out.print(vec.get(i) + " ");
    }
}