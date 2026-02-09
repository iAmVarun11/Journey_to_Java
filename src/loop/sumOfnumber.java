package loop;
import  java.util.*;
public class sumOfnumber {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int number = input.nextInt();
        Sumofnumber(number);
    }
    public static void Sumofnumber(int number){
        int sum=1;
        while(number!=0){
            int last=number%10;
            sum+=last;
            number/=10;
        }
        System.out.println("The sum is : "+sum);
    }
}
