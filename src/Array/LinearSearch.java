package Array;
import java.util.*;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = input.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }

        System.out.print("Enter the target: ");
        int target = input.nextInt();

        // Solution
        boolean flag = false; // false means not found

        for (int i = 0; i < size; i++) {
            if (array[i] == target) {
                flag = true; // true means found
                break; // Stop searching after finding the first match
            }
        }

        // Output result after loop
        if (flag) {
            System.out.println("Element found!!");
        } else {
            System.out.println("Element not found");
        }

        // Close the scanner
        input.close();
    }
}
