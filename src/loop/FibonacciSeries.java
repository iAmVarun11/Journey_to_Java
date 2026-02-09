package loop;
import java.util.*;
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the nth number : ");
        int num= input.nextInt();
         fibonacci_series( num);
        //System.out.println("The fibonacci series is : "+res);
    }
    public static void fibonacci_series(int num){
        if(num<1){
            System.out.print("Invalid number !");
            return;
        }
        int first=0;
        int second=1;
        System.out.print(first+" ");
        if(num==1)
            return;
        System.out.print(second+" ");
        for(int i=3;i<=num;i++){
            int curr=first+second;
            first=second;
            second=curr;
            System.out.print(curr+" ");
        }

    }
}
