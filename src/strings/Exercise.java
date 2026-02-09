package strings;
import java.util.*;
public class Exercise {
    public static void main(String[] args) {
         Scanner input =new Scanner(System.in);
         String s=input.nextLine();
         String str="";
         for(int i =0;i<s.length();i++){
             if(i%2==0){
                 str+="a";
             }
             else str+=s.charAt(i);
         }
        System.out.println(str);
    }
}
