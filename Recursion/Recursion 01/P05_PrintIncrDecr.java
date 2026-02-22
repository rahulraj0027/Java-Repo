public class P05_PrintIncrDecr{
    public static void printIncrDecr(int n){
        if(n==1)
        {
            System.out.println(n);
            return;
        }
        
        System.out.println(n);
        printIncrDecr(n-1);
        System.out.println(n);
    }



    public static void main(String[] args){
        int n = 5;
        printIncrDecr(n);
    }
}