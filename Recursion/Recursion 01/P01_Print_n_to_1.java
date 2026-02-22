public class P01_Print_n_to_1{

    public static void printDecr(int n)
    {
        System.out.print(n + " ");

        if(n==1)
            return;
        printDecr(n-1);
    }

    public static void main(String[] args){

        int n = 10;
        printDecr(n);
    }
}