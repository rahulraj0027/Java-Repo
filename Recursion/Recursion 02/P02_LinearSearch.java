public class P02_LinearSearch{
    public static boolean linearSearch(int[] arr, int i, int target){
        if(i == arr.length)
            return false;
        else if(arr[i] == target)
            return true;
        
            
        return linearSearch(arr, i+1, target);
        
    }


    public static void main(String[] args){
        int[] arr = {10,20,30,40,50};

        int target = 50;

        System.out.println(linearSearch(arr, 0, target));

    }
}