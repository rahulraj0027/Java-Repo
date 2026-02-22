import java.util.ArrayList;
public class P02_ReverseTheArray
{
    public static void main(String[] args)
    {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(60);

        int j = arr.size()-1;
        int i = 0;

        while(i<j)
        {
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);
        
            i++;
            j--;
        }

        System.out.println(arr);


    }
}