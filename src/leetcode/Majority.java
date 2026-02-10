package leetcode;

import java.util.Arrays;

public class Majority {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6};
        int n =arr.length;
        Arrays.sort(arr);
        System.out.println(arr[n/2]);
    }
}
