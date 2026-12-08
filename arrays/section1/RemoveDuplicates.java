package arrays;

public class RemoveDuplicates {
    public static int removeDuplicatesInSortedArray(int[] arr){
        int slow = 0;
        int fast = 0;
        int n = arr.length;
        while(fast < n){
            if(arr[slow] != arr[fast]){
                arr[++slow] = arr[fast];
            }
            fast++;
        }

        //arr[slow] = arr[fast - 1];

        return slow + 1;
    }
}
