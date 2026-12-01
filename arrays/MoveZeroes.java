package arrays;

public class MoveZeroes {
    public static void moveZeroesBruteForce(int[] arr){
        int[] temp = new int[arr.length];

        int j = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                temp[j] = arr[i];
                j++;
            }
        }

        for(int i = 0; i < arr.length; i++){
            arr[i] = temp[i];
        }

        //TIME COMPLEXITY = O(N) + O(N) = O(2N)
        //SPACE COMPLEXITY = O(N) EXTRA SPACE
    }

    public static void moveZeroesoptimal(int[] arr){
        int slow = -1;
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] == 0){
                slow = i;
                break;
            }
        }
        if(slow == - 1){
            return;
        }

        for(int fast = slow + 1; fast < n; fast++){
            if(arr[fast] != 0){
                int temp = arr[slow];
                arr[slow++] = arr[fast];
                arr[fast] = temp;
            }
        }
    }
}
