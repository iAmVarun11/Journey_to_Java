package StringBluider;
import java .util.*;
public class insertAndDelete {
    public static void main(String[]args){
        StringBuilder s=new StringBuilder("abcdef");
        s.deleteCharAt(3);
        System.out.println(s);
        s.append("xyz");
        System.out.println(s);
        s.delete(2,6);//abxefxyz  .cefx(2,5+1)
        System.out.println(s);//abyz-> abgyz
        //insert

        s.insert(2,'g');
        System.out.println(s);


    }
}
