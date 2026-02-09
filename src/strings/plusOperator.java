package strings;
import java.util.*;
public class plusOperator {
    public static void main(String[] args) {
//        System.out.println("abc"+10+20);
//        System.out.println(10+20+"abc");
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int str=input.nextInt();

        //convert int to string
        String s=""+str;
        System.out.println(s);
        System.out.println(s.length());
    }
}
