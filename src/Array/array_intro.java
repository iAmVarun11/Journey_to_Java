package Array;
import java.util.*;
public class array_intro {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in );
        System.out.print("Enter the size :");
        int size= input.nextInt();
        int[]array=new int[size];
        for(int i=0;i<size;i++){
            System.out.print("Enter the element "+(i+1)+" : ");
            array[i]= input.nextInt();
        }
        System.out.println("The array is ");
        for (int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
    }
}
