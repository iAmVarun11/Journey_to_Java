package Array;
import java .util.*;
public class array_1 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the no of student : ");
        int size= input.nextInt();
        int [] marks=new int[size];
        for (int i=0 ;i<size;i++){
            System.out.print("Enter the mark of Roll no. "+(i+1)+" : ");
            marks[i]= input.nextInt();
        }
        System.out.print("The student marks greater than 35 roll numbers are :");
        for (int i=0;i<size ;i++)
            if (marks[i] < 35) {
                System.out.print((i + 1) + " ");
            }
    }
}
