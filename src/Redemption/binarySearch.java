package Redemption;

public class binarySearch {
    public static void main(String[] args) {
     int[] arr={1,2,3,4,5,6};
        System.out.println(search(arr,5));
    }
    static int search(int [] arr,int target){

        int start=0,end=arr.length-1,mid;
        while(start<=end){
            mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
    }
    //order agnostic binary search
    static int search1(int [] arr,int target){

        int start=0,end=arr.length-1,mid;
        boolean isAsc=arr[start]<arr[end];
        while(start<=end){
            mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(isAsc){
                if(arr[mid]<target){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }else{
                if(arr[mid]<target){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }

        }
        return -1;
    }
}
