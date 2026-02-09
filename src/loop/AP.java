package loop;
import java.util.*;
public class AP {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = input.nextInt();
        ap( num);
    }

    public static void ap(int num) {

    for(int i=1;i<=3*num+1;i+=3){
        System.out.println(i);
    }
    }
}
