package arrays.section3;

import java.util.Map;
import java.util.Map.Entry;
import java.util.LinkedHashMap;

public class NumberAppearingOnce {
    //Note: See thi9s problem has only one element without duplicate, rest are doubles. So find the unique element

    public static int numberAppearingOnceBruteForce(int[] arr){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            int element = arr[i];
            int count = 0;
            for(int j = 0; j < n; j++){
                if(arr[j] == element){
                    count++;
                }
            }

            if(count == 1){
                return element;
            }
        }

        return -1;

        //TIME COMPLEXITY: O(N^2)
        //SPACE COMPLEXITY: O(1)
    }

    public static int numberAppearingOnceBetter(int[] arr){
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+ 1);
        }

        for(Entry<Integer, Integer> m: map.entrySet()){
            if(m.getValue() == 1){
                return m.getKey();
            }
        }

        return -1;

        //TIME COMPLEXITY: O(N) uses hasing as Linked hash map
        //SAPCE COMPLEXITY: O(N) if rest elements are not pair, if yes O(M/2 + 1);
    }

    public static int numberAppearingOnceOptimal(int[] arr){
        int xor = 0;

        for(int i = 0; i < arr.length; i++){
            xor ^= arr[i];
        }

        return xor;

        //TIME COMPLEXITY: O(N), but only if other numbers are pair like a ^ a = 0; 0 ^ a = a
        //SPACE COMPLEXITY: O(1)
    }
}
