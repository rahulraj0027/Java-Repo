import java.util.Scanner;
public class P09_IfElse
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n;
        

        System.out.print("Enter any integer number: ");
        n = sc.nextInt();

        if(n>0)
            System.out.println(n + " is a positive integer");
        else if(n<0)
            System.out.println(n + " is a negative integer");
        else
            System.out.println(n + " is a zero integer");

    }
}