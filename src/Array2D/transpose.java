package Array2D;
import java.util.*;
public class transpose {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the row: ");
        int n= input.nextInt();
        System.out.print("Enter the col: ");
        int m = input.nextInt();
        int[][] arr1 =new int[n][m];
        System.out.println("Enter the matrices1 ");
        for(int i=0;i<n;i++){
            for (int j = 0; j < m; j++) {
                arr1[i][j] = input.nextInt();
            }
        }
        //column wise printing
//        for (int j = 0; j < n; j++) {
//            for (int i = 0; i < m; i++) {
//                System.out.print(arr1[i][j]+" ");
//            }
//            System.out.println(" ");
//        }
        //storing
        int [][] transpose=new int[m][n];
        for(int i=0;i<n;i++){
            for (int j = 0; j < m; j++) {
                transpose[j][i]=arr1[i][j];
            }
            System.out.println();
        }
        System.out.println("Transpose of the matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        //in same
    }
}
