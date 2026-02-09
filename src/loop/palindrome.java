package loop;
import org.w3c.dom.ls.LSOutput;

import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your string : ");
        String s= input.next();
        int res=palindrome_(s);
        if (res==0){
            System.out.println("Not palindrome!");
        }else{
            System.out.println(" Palindrome !");
        }

    }
    public static int palindrome_(String s) {
        int len=s.length();
        for(int i=0;i<=len/2;i++){
            if(s.charAt(i)!=s.charAt(len-i-1))
                return 0;
        }
        return 1;
    }
}
