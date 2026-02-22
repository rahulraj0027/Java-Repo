public class P08_ReverseOfANumber{

public static int Reverse(int n, int rev){
    if(n==0){
        return rev;
    }
        
    return Reverse(n/10, rev*10 + n%10);
}

    public static void main(String[] args){
        int rev = Reverse(1234, 0);

        System.out.println(rev);
    }

}