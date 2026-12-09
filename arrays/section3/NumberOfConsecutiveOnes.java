package arrays.section3;

public class NumberOfConsecutiveOnes {
    public static int findNumberOfConsecutiverOnes(int[] arr){

        int maxLen = 0;
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 1){
                count++;
                maxLen = Math.max(maxLen, count);
            }else{
                count = 0;
            }
        }

        return maxLen;
    }   
}
