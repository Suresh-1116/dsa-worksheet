package arrays;

import java.util.Arrays;

public class LargestElementInArray {
    public static int largestElementInArrayBruteForce(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        return arr[n - 1];

        //This will find the largest element but will fails if the largest is duplicated!
        //TIME COMPLEXITY: O(NlogN) (because of sorting)
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }

    public static int largetElementInArrayOptimal(int[] arr){
        int n = arr.length;
        
        int largest = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;

        //TIME COMPLEXITY: O(N) N is length of the array
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }
}
