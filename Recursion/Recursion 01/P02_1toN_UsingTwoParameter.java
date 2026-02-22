public class P02_1toN_UsingTwoParameter{
    public static void printIncr(int n, int p){
        if(p > n)
            return;
        System.out.println(p);
        printIncr(n, p+1);
    }

    public static void main(String[] args){
        int n = 5;
        printIncr(n,1);
    }
}