package Arraylist_2d;
import java.util.*;
public class basic {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
        a.add(20);a.add(30);a.add(70);
        ArrayList<Integer>b=new ArrayList<>();
        a.add(60);a.add(50);a.add(10);
        ArrayList<Integer>c=new ArrayList<>();
        a.add(10);a.add(30);a.add(30);
        ArrayList<Integer>d=new ArrayList<>();
        a.add(70);a.add(90);a.add(20);
        List<List<Integer>> l=new ArrayList<>();
        l.add(a);l.add(b);l.add(c);l.add(d);
        for(int i =0 ; i<l.size();i++){
            List<Integer>x=l.get(i);
            for(int j =0;j<x.size();j++){
                System.out.print(x.get(j)+" ");
            }
            System.out.println();
        }
    }
}
