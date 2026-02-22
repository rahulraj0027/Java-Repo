import java.util.Scanner;
public class P14_Geometric_Progression{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, r;
        //Print like this 3, 9, 27, upto 10 terms
        
        a = 3; r = 3;
        for(int i=1; i<=10; i++)
        {
            System.out.print(a + ", ");
            a = a*r;
        }


    }
}