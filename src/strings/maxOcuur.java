package strings;
import java.util.*;
public class maxOcuur {
    public static void main(String[] args) {
         Scanner input=new Scanner (System.in);
         String s= input.next();
         int []freq=new int [26];
         for(int i =0; i<s.length();i++){
             char ch = s.charAt(i);
             int indx=(int)ch-97;
             freq[indx]++;
         }
         int maxfreq=-1;
         for(int i=0 ;i<freq.length;i++){
             maxfreq= Math.max(maxfreq,freq[i]);
         }
        for(int i=0 ;i<freq.length;i++){
            if(freq[i]==maxfreq){
                char ch =(char)(i+97);
                System.out.print(ch+" ");
            }
        }
    }
}
