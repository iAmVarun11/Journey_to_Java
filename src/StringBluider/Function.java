package StringBluider;
import java.util.*;
public class Function {
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder("abc");
        System.out.println(s);
        s.append(43);
        System.out.println(s);
        char[]ch={'w','d','s'};
        s.append(ch);
        System.out.println(s);
        int []arr={1,1,23,23};
        s.append(arr);//does not work address is append
    }
}


