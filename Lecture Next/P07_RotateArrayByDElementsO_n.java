import java.util.Scanner;
public class P07_RotateArrayByDElementsO_n
{
    public static void Reverse(int[] arr, int a, int b)
    {
        while(a<b)
        {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;

            a++;
            b--;
        }


    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5,4,8,5,1,3,2};
        int d=3;
        d = d%arr.length;

        Reverse(arr, 0, d-1);
        Reverse(arr, d, arr.length-1);
        Reverse(arr, 0, arr.length-1);

        for(int i=0; i<arr.length; i++)
            System.out.print(arr[i] + " ");
    }
}