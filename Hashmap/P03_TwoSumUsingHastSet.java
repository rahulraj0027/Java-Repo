import java.util.HashSet;
public class P03_TwoSumUsingHastSet{
    public static void main(String[] args){
        int[] arr = {8,1,3,-2,4,-7,6};
        int target = 12;
        HashSet<Integer> set = new HashSet<>();

        /*
        for(int ele : arr)
        {
            int temp = target-ele;
            if(!set.contains(temp))
                set.add(ele);
            else 
            {
                System.out.println("True");
                return;
            }
        }

        System.out.println("False");
        */

        for(int ele : arr)
        {
            int temp = target-ele;
            if(set.contains(temp))
                System.out.println("True");
            
            set.add(ele);
        }

        System.out.println("False");
    }
}