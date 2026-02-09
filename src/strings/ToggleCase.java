package strings;
import java.util.*;
public class ToggleCase {
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);
        StringBuilder sb=new StringBuilder(input.nextLine());
        int len=sb.length();
        for(int i=0; i<len;i++){
            char ch =sb.charAt(i);
            int ascii=(int)ch;
            if(ascii>=65&&ascii<=90){
                ascii+=32;
                ch=(char)ascii;
                sb.setCharAt(i,ch);
            }
            else if(ascii>=97&&ascii<=122){
                ascii-=32;
                ch=(char)ascii;
                sb.setCharAt(i,ch);
            }

        }
        System.out.println(sb);
    }
}
