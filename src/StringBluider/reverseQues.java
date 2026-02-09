package StringBluider;
import java.util.*;
public class reverseQues {
    public static void main(String[] args) {
        //i am raghav garg=> i ma vahgar grag
        Scanner input =new Scanner (System.in);
        StringBuilder sb=new StringBuilder(input.nextLine());
        int len=sb.length();
        int i=0,j=0;
        while(j<len){
            if(sb.charAt(j)!=' ')j++;
            else{
                reverse(sb,i,j-1);
                i=j+1;
                j=i;
            }
        }
        reverse(sb,i,j-1); //for last word
        System.out.println(sb);

    }
    public static void reverse(StringBuilder sb,int i ,int j){
        while(i<=j){
          char temp =sb.charAt(i);
          sb.setCharAt(i,sb.charAt(j));
          sb.setCharAt(j,temp);
          i++;j--;
        }
    }
}
