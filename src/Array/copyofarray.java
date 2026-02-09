package Array;
import java.util.*;
public class copyofarray {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8};
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
//        int []nums=arr;//sallow copy
//        for(int ele:nums){
//            System.out.print(ele+" ");
//        }
        //deepcopy(bulitint )
        int[]brr=Arrays.copyOf(arr,arr.length);
        brr[0]=50;
        for(int ele:brr){
            System.out.print(ele+" ");
        }
        System.out.println(arr[0]);
        //self
        int[]crr=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            crr[i]=arr[i];
        }
      for(int ele:crr){
          System.out.print(ele+" ");
      }
    }
}
