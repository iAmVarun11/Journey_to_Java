package Binary_serach;
 import java.util.*;
public class lower_bound {
    public static void print(int []arr ){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int []arr={10,23,46,46,89,91,107,140,264};
        int n = arr.length;
       int lo=0,hi=n-1;
       int lb=n;
       int x=46;
       while(lo<=hi){
           int mid=lo+(hi-lo)/2;
           if (arr[mid]>=x){
               lb=Math.min(lb,mid);
               hi=mid-1;
           }
           else lo=mid+1;
       }
        System.out.println(lb);
    }

}
