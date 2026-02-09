package Recursion;
import java.util.*;
public class oneton {
    public static void print(int x,int n){
        if(x>n)return;
        System.out.println(x);
        print(x+1,n);
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the number to print till : ");
        int n=input.nextInt();
        print(1,n);
    }

}
