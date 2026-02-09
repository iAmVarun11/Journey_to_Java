package Array2D;
import java.util.*;
public class rollnoandmarks {
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);
        System.out.print("Enter the no of student: ");
        int m= input.nextInt();
        int [][] arr=new int[m][2];
        for (int i=0;i<m;i++){
           // System.out.println("Enter the roll no: ");

            for(int j=0;j<2;j++){
               // System.out.println("Enter the marks :");
                arr[i][j]=input.nextInt();
            }
        }
        for (int i=0;i<m;i++){
            for(int j=0 ;j<2;j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println(" ");
        }

    }
}
