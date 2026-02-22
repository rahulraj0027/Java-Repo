import java.util.Scanner;
public class P11_AbsValueUsingTernary{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any integral number: ");
        int n = sc.nextInt();

        int abs;
        abs = (n<0) ? -n : n;

        System.out.println("Absolute = " + abs);


    }
}
