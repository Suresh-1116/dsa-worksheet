package arrays;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] argsd){
        int[] arr = new int[]{ 1, 1, 2, 3, 4, 4, 5, 8, 8, 8, 8, 9, 9};
        int[] arr1 = new int[]{ 1, 2, 3, 4, 4, 5, 8, 8, 9};
        //System.out.print(LargestElementInArray.largestElementInArrayBruteForce(arr));
        //System.out.println(LargestElementInArray.largetElementInArrayOptimal(arr));
        //System.out.println(SecondLargestElementInArray.secondLargestElementInArrayBruteForce(arr));
        //System.out.println(SecondLargestElementInArray.secondLargestElementInArrayBetter(arr));
        //System.out.println(SecondLargestElementInArray.secondLargestElementInArrayOptimal(arr));
        //System.out.println(IsSorted.isArraySorted(arr));
        // int slow = RemoveDuplicates.removeDuplicatesInSortedArray(arr);
        // for(int i = 0; i < slow; i++){
        //     System.out.print(arr[i] + " ");
        // }

        //RotateArray.rotateArrayByOneStepLeft(arr);

        //RotateArray.rotateArrayByKStepsLeftBruteForce(arr, 12);

        //RotateArray.rotateArrayByKStpesLeftOptimal(arr, 12);
        //MoveZeroes.moveZeroesBruteForce(arr);

        //MoveZeroes.moveZeroesoptimal(arr);

        //List<Integer> result = UnionOfArray.unionOfTwoSortedArray(arr, arr1);
        List<Integer> result = UnionOfArray.intersectionOfTwoSortedArray(arr, arr1);
        System.out.println(result);

        
    }
}
