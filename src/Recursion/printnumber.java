package Recursion;
import java.util.*;
public class printnumber {
    public static void print (int n){
        if(n==0)return;
        System.out.println(n);
        print(n-1);
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the number to print till : ");
        int n=input.nextInt();
       print(n);
    }
}
