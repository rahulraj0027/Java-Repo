public class experiment{
    static int x = 5;

    public static void fun(){
        System.out.println(x);
        x = 10;
        System.out.println(x);
        int x = 15;
        System.out.println(x);
        x = 1;
    }

    public static void main(String[] args){
        System.out.println(x);
        fun();
        System.out.println(x);

    }   

}