package arrays.section3;

import java.util.Arrays;

public class FindMissingNumber {
    public static int findMissingNumberBruteForce(int[] arr){
        int n = arr.length;
        for(int i = 1; i <= n; i++){
            int flag = 0;
            for(int j = 0; j < n; j++){
                if(arr[j] == i){
                    flag = 1;
                    break;
                }
            }
            if(flag == 0){
                return i;
            }
        }
        return -1;
    }

    public static int findMissingNumberBetterSolution(int[] arr){
        int n = arr.length;
        int[] hash = new int[n + 2];
        Arrays.fill(hash, - 1);
        for(int i = 0; i < n; i++){
            hash[arr[i]] = 0;
        }

        for(int i = 1; i < hash.length; i++){
            if(hash[i] != 0){
                return i;
            }
        }

        return -1;
    }

    public static int findMissingNumberUsingSum(int[] arr){
        int n = arr.length;
        
        int totSum = ((n + 1) * (n + 2))/2;

        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }

        return totSum - sum;
    }

    public static int findMissingNumberUsingXOR(int[] arr){
        int xor1 = 0;
        int xor2 = 0;
        int n = arr.length;

        for(int i = 0; i < n; i++){
            xor1 ^= arr[i];
            xor2 ^= i + 1;
        }

        xor2 = xor2 ^ (n +1);

        return xor2 ^ xor1;
    }

}
