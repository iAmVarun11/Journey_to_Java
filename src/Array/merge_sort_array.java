package Array;
import  java .util.*;
public class merge_sort_array {
    public static void main(String[] args) {
        int [] a ={1,3,4,7};
        int [] b={2,5,6,8};
        int m=a.length,n=b.length;
        int [] c =new int[m+n];
        int i=0;int j=0;int k=0;
        while (i < a.length && j < b.length){
            if(a[i]<=b[j]){
                c[k]=a[i];
                i++;k++;
            }
            else{
                c[k]=b[j];
                j++;k++;
            }
        }
        if(i==a.length){
            while(j<b.length){
                c[k]=b[j];
                j++;
                k++;
            }
        }
        if(j==b.length){
            while(i<a.length){
                c[k]=a[i];
                i++;
                k++;
            }
        }
        for (int ele:c){
            System.out.print(ele+" ");
        }
    }
}
