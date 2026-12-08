package arrays;

import java.util.Arrays;

public class SecondLargestElementInArray {
    public static int secondLargestElementInArrayBruteForce(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);
        int largest = arr[n - 1];
        int secondLargest = Integer.MIN_VALUE;

        for(int i = n - 2; i >= 0; i++){
            if(arr[i] != largest){
                secondLargest = arr[i];
                break;
            }
        }
        return secondLargest;

        //TIME COMPLEXITY: O(NlogN)  + O(N) (NlogN because of sorting and N for worst case)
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
            if(arr[i] > secondLargest && arr[i] != largest){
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


//SIMILIARLY DO FIND THE SECOND SMALLEST ELEMENT IN THE ARRAY!