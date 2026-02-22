import java.util.Vector;
import java.util.Collections;
public class P03_CreatingAVector{
    public static void main(String[] args)
    {
        Vector<Integer> vec = new Vector<>();
        vec.add(5);
        vec.add(9);
        vec.add(1);
        vec.add(4);
        vec.add(3); 
        
        System.out.println(vec);

        int n = vec.size(); 
        int m = vec.capacity();
        System.out.println("Size of the vector now = " +  n);
        System.out.println("Capacity of the vector now = " +  m);
        vec.remove(1); //Index 1 par pada hua value get remove
        System.out.println(vec);
        vec.add(1,7); //Index 1 par 7 ki entry ho gayi aur baki elements right shift ho gaye
        System.out.println(vec);
        System.out.println(vec.get(2)); // second index par padi hui elements accessed
        vec.set(2, 0); // index 2 par padi hui value 0 se overwrite ho gayi...


        System.out.println(vec);
        Collections.reverse(vec);
        System.out.println(vec);

    }
}