package Binary_serach;

public class Binary_search {
    public static void main(String[] args) {
        int []arr={10,23,46,89,91,107,140,264};
        int n = arr.length;
        int high=n-1;
        int target=46;
        int low=0;
        boolean flag=false;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                flag=true; break;
            } else if (arr[mid]>target) high=mid-1;
            else if(arr[mid]<target)low=mid+1;
        }
        if(flag==true) System.out.println("target found");
        else System.out.println("target not found");
    }
}
