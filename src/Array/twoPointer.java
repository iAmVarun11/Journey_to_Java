package Array;

public class twoPointer {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8,9};
        int n=arr.length;
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        int i=0;
        int j=n-1;
        while(i<=j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        System.out.println();
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
