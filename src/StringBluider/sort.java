package StringBluider;
import java.util.*;
public class sort {
    public static void main(String[] args) {
         Scanner input=new Scanner (System.in);
         String s=input.nextLine();
         char[]ch=s.toCharArray();
         for(char ele:ch){
             System.out.print(ele);
         }
        System.out.println();
         Arrays.sort(ch);
        for(char ele:ch){
            System.out.print(ele);
        }
    }
}
