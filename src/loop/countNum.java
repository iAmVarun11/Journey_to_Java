package loop;
import java .util.*;
public class countNum {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int number = input.nextInt();
        num_count(number);
    }
    public static void num_count(int number){
        int count=0;
        while (number!=0){
            number/=10;
            count++;
        }
        System.out.println("total no of digit: "+ count);
    }
}
