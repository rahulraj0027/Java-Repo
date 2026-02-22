import java.util.Scanner;
public class P06_RotateArrayByDElementsO_n_square
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        int[] arr = {4,3,2,1,5,6};

        int d=7;
        d = d%arr.length;
        int i, j;
        for(i=1; i<=d; i++)
        {   
            int temp = arr[0];
            for(j=0; j<arr.length-1; j++)
            {
                arr[j] = arr[j+1];
            }
            arr[j] = temp;
        }
        for(i=0; i<arr.length; i++)
            System.out.print(arr[i] + " ");

    }
}