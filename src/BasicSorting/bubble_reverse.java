package BasicSorting;

public class bubble_reverse {
    public static void main(String[] args) {
        int [] arr={5,8,-3,8,10};
        int len =arr.length;
        print(arr);

        for(int i=0;i<len-1;i++){
            boolean flag=true;
            for (int j = 0; j <len-1-i; j++){
                if(arr[j]<arr[j +1]){
                    int temp=arr[j];
                    arr[j]=arr[j +1];
                    arr[j +1]=temp;
                    flag=false;
                }
            }
            if(flag==true)break;
        }
        print(arr);
    }
    public static void print(int[]arr){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

}
