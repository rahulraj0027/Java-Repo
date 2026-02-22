import java.util.Scanner;
public class P16_Print_Alphabets_with_ASCII{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        for(char i='A'; i<='Z'; i++)
        {
            System.out.println(i + " - " + (int)i);
        }


    }
}