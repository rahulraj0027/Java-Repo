import java.util.Scanner;
public class P17_Print_All_Factors_Badhiyaaa{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any input: ");
        int n = sc.nextInt();

        for(int i=1; i<=Math.sqrt(n); i++)
        {
            if(n%i==0)
                System.out.print(i + " " + n/i + " ");
        }    


    }
}