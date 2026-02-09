package StringBluider;
import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        String s="anagram", t = "nagaram";
        char[]s1=s.toCharArray();
        Arrays.sort(s1);
        char[]t1=t.toCharArray();
        Arrays.sort(t1);
        if (Arrays.equals(s1, t1)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
