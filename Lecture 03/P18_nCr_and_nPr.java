import java.util.Scanner;
public class P18_nCr_and_nPr{
    public static int fact(int n)
    {
        int fact = 1;
        for(int i=n; i>1; i--)
            fact *= i;
        
        return fact;
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter n and r value in P and C: ");
        int n = sc.nextInt();
        int r = sc.nextInt();

        int Combination = fact(n) / (fact(r) * fact(n-r));
        int Permutation = Combination * fact(r);

        System.out.println("Combination = " + Combination);
        System.out.println("Permutation = " + Permutation);

    }
}