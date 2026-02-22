import java.util.Scanner;
public class P01_PrintElementsOfArray{
    public static void printArray(int[] arr, int i){
        if(i==arr.length)
            return;

        System.out.print(arr[i] + "\t");
        printArray(arr, i+1);

    }


    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i=0; i<5; i++)
            arr[i] = sc.nextInt();

        printArray(arr, 0);

    }
}