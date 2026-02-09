package Coding_leetcode;
import java.util.*;

public class SubSquence {
    public static boolean isSubseq(String str, String seq) {
        int i = 0;
        int j = 0;
        while (i < str.length()&&j<seq.length()) {
            if (str.charAt(i) == seq.charAt(j)) {
                j++;
            }
            i++;
        }
        return j== seq.length();
    }
    public static void main(String[] args) {
        System.out.println(isSubseq("abcde", "ace")); // true
        System.out.println(isSubseq("abcde", "aec")); // false
    }
}
