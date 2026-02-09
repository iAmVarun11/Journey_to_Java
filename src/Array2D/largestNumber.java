package Array2D;
import java.util.*;
public class largestNumber {
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);
        int n= input.nextInt();
        int m = input.nextInt();
        int arr[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]= input.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }

        //code for finding the largest number
        int max=arr[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (arr[i][j]>max){
                    max=arr[i][j];
                }
            }
        }
        System.out.println("largest number: " +max);
    }
}
