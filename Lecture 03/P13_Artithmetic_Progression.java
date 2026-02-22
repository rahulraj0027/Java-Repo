import java.util.Scanner;
public class P13_Artithmetic_Progression{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // We have to print like this: 2, 6, 10 ,..... upto 20 terms
        int a = 2;
        int d = 4;

        for(int i=1; i<=20; i++)
        {
            System.out.print(a + ", ");
            a += d;
        }
    }
}