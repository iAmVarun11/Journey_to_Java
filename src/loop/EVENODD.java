package loop;
import java.util.*;
public class EVENODD {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num= input.nextInt();
//        even_odd(num);
        divide(num);
    }
    public static void even_odd(int num){
        for(int i=1;i<=num;i++){
           if(i%2==0){
               System.out.println(i);
           }
        }

    }
    public static void divide(int num){
        for(int i=1;i<=num;i++){
            if(i%3==0||i%5==0){
                System.out.println(i);
            }
        }
    }
}
