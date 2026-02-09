package Array;


import java.util.*;

public class secondLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = input.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            max = Math.max(max, array[i]);
        }
        int sln=Integer.MIN_VALUE;
        for (int i=1;i<size ;i++){
            if(array[i]>sln && max!=array[i]) {
                //if (array[i] > max) max = array[i];
                sln=array[i];
            }
        }
        System.out.println(sln);

    }
}
