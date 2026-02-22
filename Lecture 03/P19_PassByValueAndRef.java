public class P19_PassByValueAndRef
{
    public static void check(int &a)
    {
        *a = 20;
    }

    public static void main(String[] args)
    {
        int a = 10;
        
        check(a);
        System.out.println(a);


    }
}