public class P02_Print1toN{
    public static void Print1toN(int n){
        if(n==1){
            System.out.print(n + " ");
            return;
        }
            
        Print1toN(n-1);
        System.out.print(n + " ");
    }

    public static void main(String[] args){
        int n = 5;
        Print1toN(n);
    }
}