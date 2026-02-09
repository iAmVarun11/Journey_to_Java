package Array;
import java.util.*;
public class product_of_array {
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);
        System.out.print("Enter the size of array : ");
        int size = input.nextInt();
        int [] arr= new int [size];
        for(int i =0 ; i<arr.length;i++){
            System.out.print( "Enter the element  "+ (i+1)+": ");
            arr[i]= input.nextInt();
        }
        int ans=1;
        for(int i=0;i<arr.length;i++){
            ans*=arr[i];
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println( );

        System.out.println("product of array :  " + ans);
    }
}
