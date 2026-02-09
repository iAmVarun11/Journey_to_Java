package Array;
import java .util.*;
public class sort0_1_2 {
    public static void main(String[] args) {
        int[] arr ={0,1,2,0,1,2,1,2,0,0,0,};
        int n=arr.length;
//        //method no 1
//        int noofzero=0;int noofone=0; int nooftwo=0;
//        for(int i=0;i<n;i++){
//            if(arr[i]==0)noofzero++;
//            else if (arr[i]==1)noofone++;
//            else nooftwo++;
//        }
//        for(int i=0;i<n;i++){
//            if(i<noofzero)arr[i]=0;
//            else if (i<noofzero+noofone)arr[i]=1;
//            else arr[i]=2;
//
//        }
        //method dutch flag algo
         int low=0;int mid=0;int high=n-1;;
         while(mid<=high){
        if(arr[mid]==0){
            int temp= arr[low];
            arr[low]=arr[mid];
            arr[mid]=temp;
            low++;
            mid++;

        }else if(arr[mid]==1)mid++;
        else { //arr[i]==2;
            int temp= arr[mid];
            arr[mid]=arr[high];
            arr[high]=temp;
            high--;
             }

         }
        System.out.println( );
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
