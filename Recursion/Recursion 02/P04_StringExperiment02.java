import java.util.ArrayList;
public class P04_StringExperiment02{
    public static void change(ArrayList<String> newArr){
        newArr.set(0, "Juhi");
    }
    public static void main(String[] args){
        ArrayList<String> arr = new ArrayList <>();

        arr.add("Rahul");
        arr.add("Raj");
        arr.add("Kumar");

        change(arr);

        System.out.print(arr);
    }
}