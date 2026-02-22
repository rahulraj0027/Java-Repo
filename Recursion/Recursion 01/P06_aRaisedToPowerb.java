public class P06_aRaisedToPowerb{
    public static int power(int a, int b){
        if(b==0){
            return 1;
        }
        
        return a * power(a, --b);
    }

    public static void main(String[] args){
        int ans = power(5,3);
        System.out.println(ans);
    }
}