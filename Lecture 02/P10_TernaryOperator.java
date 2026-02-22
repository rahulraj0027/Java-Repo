import java.util.Scanner;
public class P10_TernaryOperator{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any integer: ");
        int n = sc.nextInt();

        System.out.println((n%2 == 0) ? "Even" : "Odd");
        // (n%2 == 0) ? System.out.print("Even") : System.out.print("Odd"); //Java me ye likhna galat hai... okayyyy
         
    }
}