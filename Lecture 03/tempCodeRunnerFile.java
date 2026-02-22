import java.util.Scanner;
public class P15_Print_this_series{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // Print like this: 1 n 2 n-1 3 n-2 .... 
        // Like if n = 10 then 1 10 2 9 3 8 4 7 5 6
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for(int i=1; i<n; i++, n--)
        {
            System.out.printn(i + " " + n + " ");
        }
            


    }
}