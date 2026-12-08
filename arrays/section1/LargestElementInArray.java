package arrays;

import java.util.Arrays;

public class LargestElementInArray {
    public static int largestElementInArrayBruteForce(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        return arr[n - 1];

        //TIME COMPLEXITY: O(NlogN) (because of sorting)
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }

    public static int largetElementInArrayOptimal(int[] arr){
        int n = arr.length;
        
        int largest = arr[0];

        for(int i = 1; i < n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;

        //TIME COMPLEXITY: O(N) N is length of the array
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }
}

//SIMILIARLY WE CAN DO FIND THE SMALLEST ELEMENT IN THE ARRAY
