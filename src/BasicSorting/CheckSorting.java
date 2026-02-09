package BasicSorting;

public class CheckSorting {
    public static void main(String[] args) {
      int [] arr={1,2,4,6,8,9};
      int len =arr.length;
      boolean flag=true;
      for(int i =0;i<len-1;i++){
          if(arr[i]>arr[i+1]){
              flag=false;
              break;
          }
      }
      if(flag==true) System.out.println("Sorted");
      else System.out.println("unsorted");
    }
}
