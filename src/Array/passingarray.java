package Array;

public class passingarray {
    public static void main(String[] args) {
        int []array={1,2,3,5,1,4,2,2,3,};
        System.out.println(array[0]);
        change(array);
        System.out.println(array[0]);
    }
    public static  void change (int[]x){
        x[0]=50;

    }
}
