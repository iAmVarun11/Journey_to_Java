package Array;
import java.util.*;
public class sort0and1 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1};
        int n = arr.length;
//      int noofzero=0;
//      for(int i=0;i<n;i++){
//          if(arr[i]==0) noofzero++;
//
//      }
//      for(int i=0 ;i<n;i++){
//          if(i<noofzero)arr[i]=0;
//          else arr[i]=1;
//      }


        //method no. 2
        int i=0 ;int j=n-1;
        while(i<j){
            if(arr[i]==0)i++;
            if(arr[j]==1)j--;
            if(i>j)break;
            if(arr[i]==1&&arr[j]==0){
                arr[i]=0;
                arr[j]=1;
                i++;
                j--;
            }
        }
        System.out.println();
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
