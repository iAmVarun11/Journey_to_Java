package Array2D;
import java.util.*;

public class basic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] arr = new int[3][3];

        // Input elements into 2D array
        System.out.print("Enter 9 elements for a 3x3 matrix:");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                arr[row][col] = input.nextInt();
            }
        }

        // Output the 2D array
        System.out.println("Matrix is:");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }

        //input.close(); // Always a good habit to close the Scanner
    }
}
