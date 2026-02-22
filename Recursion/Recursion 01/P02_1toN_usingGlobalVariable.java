public class P02_1toN_usingGlobalVariable{
    static int n;

    public static void printIncr(int x){
        if(x > n)
            return;
        System.out.println(x);
        printIncr(x+1); 
    }

    public static void main(String[] args){
        n = 5;
        printIncr(1);
    }
}