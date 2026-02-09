package loop;
import java.util.*;
public class loop_basic {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number which u want to print table :");
        int n= input.nextInt();
        table(n);
    }

    public static  int table(int n) {
        for (int i=1;i<=10;i++){
            System.out.println(n+" X "+i+" = "+i*n);
        }
        return 1;
    }
}
