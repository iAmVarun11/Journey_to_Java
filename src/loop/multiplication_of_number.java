package loop;

import java.util.Scanner;

public class multiplication_of_number {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int number = input.nextInt();
        multipleofnumber(number);
    }
    public static void multipleofnumber(int number){
        int sum=1;
        while(number!=0){
            int last=number%10;
            sum*=last;
            number/=10;
        }
        System.out.println("The PRODUCT IS is : "+sum);
    }
}
