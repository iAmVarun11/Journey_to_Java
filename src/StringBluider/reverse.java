package StringBluider;
import java.util.*;
public class reverse {
    public static void main(String[] args) {
         Scanner input =new Scanner (System.in);
         StringBuilder sb=new StringBuilder(input.nextLine());
         int len=sb.length();
         for(int i=0;i<len/2;i++){
             char temp=sb.charAt(i);
             sb.setCharAt(i,sb.charAt(len-1-i));
             sb.setCharAt(len-1-i,temp);
         }
        System.out.println(sb);

         sb.reverse();
        System.out.println(sb);
    }
}
