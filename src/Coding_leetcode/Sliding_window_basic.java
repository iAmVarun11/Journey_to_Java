package Coding_leetcode;

public class Sliding_window_basic {
    public static int findMaxSumSubarray(int []arr,int k) {
        int Window_Sum = 0;
        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            maxSum = 0;

            int start = 0;
            for (int end = 0; end < arr.length; end++) {
                Window_Sum = Window_Sum + arr[end];
                if (end > k - 1) {
                    maxSum = Math.max(maxSum, Window_Sum);
                    Window_Sum = Window_Sum - arr[start];
                    start++;
                }
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int k=3;
        int []arr={2,7,3,5,8,1};
        findMaxSumSubarray(arr,k);
    }
}
