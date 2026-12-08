package arrays;

import java.util.*;

public class UnionOfArray {
    public static List<Integer> unionOfTwoSortedArray(int[] arr1, int[] arr2){
        //THIS IS OPTIMAL AND BRUTE CAN BE DONE USING SET (LINKEDSET OR TREESET)
        List<Integer> result = new ArrayList<>();

        int n1 = arr1.length;
        int n2 = arr2.length;
        int first = 0;
        int second = 0;
        while(first < n1 && second < n2){
            if(arr1[first] > arr2[second]){
                if(result.size() == 0 || result.get(result.size() - 1) != arr2[second])
                    result.add(arr2[second]);
                second++;
            }
            else if(arr1[first] < arr2[second]){
                if(result.size() == 0 || result.get(result.size() - 1) != arr1[first])
                    result.add(arr1[first]);
                first++;
            }
            else{
                if(result.size() == 0 || result.get(result.size() - 1) != arr1[first])
                    result.add(arr1[first]);
                first++;
                second++;
            }
        }

        while(first < n1){
            if(result.size() == 0 || result.get(result.size() - 1) != arr1[first])
                result.add(arr1[first]);
            first++;
        }

        while(second < n2){
            if(result.size() == 0 || result.get(result.size() - 1) != arr2[second])
                result.add(arr2[second]);
            second++;
        }


        return result;

        //TIME COMPLEXITY: O(N1 + N2)
        //SPACE COMEPLEXITY: O(N1 + N2)
    }

    public static List<Integer> intersectionOfTwoSortedArray(int[] arr1, int[] arr2){
        List<Integer> result = new ArrayList<>();
        int n = arr1.length;
        int m = arr2.length;

        int i = 0;
        int j = 0;

         while(i < n && j < m){
            if(arr1[i] > arr2[j]){
                j++;
            }
            else if(arr1[i] < arr2[j]){
                i++;
            }
            else{
                result.add(arr1[i]);
                i++;
                j++;
            }
         }

        return result;

        //TIME COMPLEXITY: O(N1 + N2)
        //SPACE COMPLEXITY: O(1)
    }
}
