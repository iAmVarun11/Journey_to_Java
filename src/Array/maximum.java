package Array;
import java.util.*;
public class maximum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size: ");
        int size = input.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = input.nextInt();
        }
        int max =array[0];
        for (int i=1;i<size ;i++){
          if(array[i]>max){
              max =array[i];
          }
        }
        System.out.println("The maximum number is " + max);
    }
}
