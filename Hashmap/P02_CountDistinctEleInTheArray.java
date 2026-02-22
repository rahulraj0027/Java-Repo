import java.util.HashSet;
public class P02_CountDistinctEleInTheArray{
    public static void main(String[] args){
        int[] arr = {5,4,5,8,7,4,6,2,1,4,5,6,9};
        HashSet<Integer> set = new HashSet<>();

        for(int ele : arr)
            set.add(ele);
        
        System.out.println("No of distinct elements in the array is " + set.size());
    }
}