package Binary_serach;

public class question {
    public static void main(String[] args) {
        int []nums={1,3,5,6};
        int target=5;
        int n=nums.length;
        int lo=0,hi=n-1;
        int indx=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(nums[mid]==target){
                indx=mid;
                break;
            }else if(nums[mid]>target){
                hi=mid-1;
            }else lo=mid+1;
        }
        System.out.println(indx);
    }
}
