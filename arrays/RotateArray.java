package arrays;

public class RotateArray {
    public static void rotateArrayByOneStepLeft(int[] arr){
        int temp = arr[0];
        for(int i = 1; i < arr.length; i++){
            arr[i - 1] = arr[i];
        }

        arr[arr.length - 1] = temp;

        //TIME COMPLEXITY = O(n)
        //SPACE COMPLEXITY = O(1)
    }
    public static void rotateArrayByKStepsLeftBruteForce(int[] arr, int k){
        int n = arr.length;
        k %= n;

        int[] temp = new int[k];
        for(int i = 0; i < k; i++){
            temp[i] = arr[i];
        }

        for(int i = k; i < n; i++){
            arr[i - k] = arr[i];
        }

        for(int i = n - k; i < n; i++){
            arr[i] = temp[i - (n - k)];
        }

        //TIME COMPLEXITY = O(K) + O(N - K) + O(K) = O(N + K)
        //SPACE COMPLEXITY = O(K)
    }

    private  static void reverse(int[] arr, int left, int right){
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void rotateArrayByKStpesLeftOptimal(int[] arr, int k){
        int n = arr.length;
        k %= n;
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);

        //TIME COMPLEXITY = O(2N) previous is better in time but not in same than this
        //SPACE COMPLEXITY = O(1) in-place reversing so no extra space
    }
}
