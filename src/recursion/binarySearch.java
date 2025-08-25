package recursion;

public class binarySearch {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};

        System.out.println(find(arr,9,0,arr.length-1));
    }
    static boolean find(int[] arr, int target,int s,int e){
        if(s>e){
            return false;
        }

        int m=s+(e-s)/2;
        if(arr[m]==target){
            return true;
        }
        if(arr[m]>target){
             return find(arr,target,0,m-1);
        }
        if(arr[m]<target){
            return find(arr,target,m+1,e);
        }
        return false;
    }
}
