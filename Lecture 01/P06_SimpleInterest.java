import java.util.Scanner;
public class P06_SimpleInterest{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int p, r, t;
        double si;
        System.out.print("Enter principal: ");
        p = sc.nextInt();
        System.out.print("Enter Rate: ");
        r = sc.nextInt();
        System.out.print("Enter Time: ");
        t = sc.nextInt();

        si = (p*r*t) / 100.0;

       // System.out.println("The Simple Interest = " + si);
        System.out.printf("The Simple Interst = %.5f", si);




    }



}