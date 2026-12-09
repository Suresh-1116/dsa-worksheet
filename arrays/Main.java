package arrays;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import arrays.section3.FindMissingNumber;
import arrays.section3.NumberAppearingOnce;
import arrays.section3.NumberOfConsecutiveOnes;

public class Main {
    public static void main(String[] argsd){
        int[] arr = new int[]{ 1, 1, 2, 3, 4, 4, 5, 8, 8, 9, 9, 2, 5, 3};
        int[] arr1 = new int[]{ 1, 2, 3, 4, 4, 5, 8, 8, 9};
        int[] arr2 = new int[]{1, 2, 3, 4, 5, 7, 8};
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
        //List<Integer> result = UnionOfArray.intersectionOfTwoSortedArray(arr, arr1);

        //int result = FindMissingNumber.findMissingNumberBruteForce(arr2);

        //int result = FindMissingNumber.findMissingNumberBetterSolution(arr2);
        //int result = FindMissingNumber.findMissingNumberUsingSum(arr2);

        //int result = FindMissingNumber.findMissingNumberUsingXOR(arr2);

        //int result = NumberOfConsecutiveOnes.findNumberOfConsecutiverOnes(arr);
        //int result = NumberAppearingOnce.numberAppearingOnceBruteForce(arr);

        //int result = NumberAppearingOnce.numberAppearingOnceBetter(arr);

        int result = NumberAppearingOnce.numberAppearingOnceOptimal(arr);
        System.out.println(result);

        
    }
}
