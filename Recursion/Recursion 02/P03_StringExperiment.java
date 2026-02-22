public class P03_StringExperiment{
    public static void change(String arr){
        arr = "Raj";
    }
    public static void main(String[] args){
        String str = "Rahul";

        System.out.println(str);
        change(str);

        System.out.println(str);
    }
}