package conditional;
import java.util.*;
public class evenOdd {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num= input.nextInt();
        even_odd(num);
    }

    public static void even_odd(int num) {
        if(num%2==0){
            System.out.println("Number is even!!");
        }else{
            System.out.println("Number is odd");
        }

    }
}
