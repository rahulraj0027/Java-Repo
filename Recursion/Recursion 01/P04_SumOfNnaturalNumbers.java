public class P04_SumOfNnaturalNumbers{
    public static int SumOfNnumbers(int n){
        if(n==1)
            return 1;
            
        return (n + SumOfNnumbers(n-1));
    }

    public static void main(String[] args){
        int n = 5;

        int sum = SumOfNnumbers(n);
        System.out.println(sum);
    }
}