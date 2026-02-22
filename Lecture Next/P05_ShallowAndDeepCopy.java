import java.util.Scanner;
import java.util.Arrays;
public class P05_ShallowAndDeepCopy
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 4, 1, 6, 9 ,7};
        
        int[] x = arr; // x is a shallow copy of arr
        x[1] = 40;

        System.out.println(arr[1]); //here arr[1] prints 40 not 4, that means x is a shallow copy of arr

        int[] y = Arrays.copyOf(arr, arr.length);

        y[1] = 50;

        System.out.println(arr[1]); //here arr[1] prints 40 not 50, that means x is a deep copy of arr



    }
}