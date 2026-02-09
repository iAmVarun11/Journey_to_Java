package Array2D;
import java.util.*;
public class Add_Two_matrices {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int n= input.nextInt();
        System.out.print("Enter the col: ");
        int m = input.nextInt();
        int[][] arr1 =new int[n][m];
        int[][] arr2 = new int[n][m];
        int [][] result=new int [n][m];
        System.out.println("Enter the matrices1 ");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr1[i][j]= input.nextInt();
            }
        }
        System.out.println("Enter the matrices2 ");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr2[i][j]= input.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                result[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
}
