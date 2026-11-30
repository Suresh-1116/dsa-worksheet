package arrays;

import java.util.Arrays;

public class SecondLargestElementInArray {
    public static int secondLargestElementInArrayBruteForce(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length - 2];

        //This will find the second largest element but will fails if the largest is duplicated 
        // works if all the elements are distinct!
        //TIME COMPLEXITY: O(NlogN) (because of sorting)
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }

    public static int secondLargestElementInArrayBetter(int[] arr){
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }

        for(int i = 0; i < n; i++){
            if(arr[i] > secondLargest &&arr[i] != largest){
                secondLargest = arr[i];
            }
        }

        return secondLargest;

        //TIME COMPLEXITY: O(N) + O(N) = O(2N) we are itrating two time on array
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)

    }

    public static int secondLargestElementInArrayOptimal(int[] arr){
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i] > secondLargest && arr[i] != largest){
                secondLargest = arr[i];
            }
        }

        return secondLargest;

        //TIME COMPLEXITY: O(N) solves in single iteration
        //SPACE COMPLEXITY: O(1) (Extra Spcae without inclusion of input array space)
    }
}
