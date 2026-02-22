import java.util.Scanner;
public class P04_InputFromTheUser
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter any Integral Number: ");
        int n = sc.nextInt();

        System.out.println("The Given Input is " + n);

    }
}