package concept;

import java.util.Arrays;

public class sample {
    public static void main(String[] args) {

        int[]arr={-1,2,3,3,4,5,-1};
        System.out.println(Arrays.toString(find5(arr,4)));

    }
    static int[] find(int[] old,int[] newer){
        newer[0]=old[0];

        for (int i = 1; i <old.length; i++) {
            newer[i]=old[i]+old[i-1];
        }
        return newer;
    }
    // max area  code 11
    static int find2(int[] heights){
        int res=0;
        int area=0;
        int l=0,r=heights.length-1;
        while(l<r){
            area=(l-r)*Math.min(heights[l],heights[r]);
            res=Math.max(res,area);
            if(heights[l]<heights[r]){
                l++;
            }
            else{
                r++;
            }
        }
        return res;
    }
    //constant window
    static int find3(int[] arr, int k){
        int maxSum=0;
        for (int i = 0; i <k; i++) {
            maxSum+=arr[i];
        }
        int currentSum=maxSum;
        for (int i = k; i <arr.length; i++) {
            currentSum+=arr[i]-arr[i-k];
            maxSum=Math.max(currentSum,maxSum);
        }
        return maxSum;
    }
    // max sub array
    static int[] find5(int [] arr, int k){
        int maxSum=0;
        for (int i = 0; i <k ; i++) {
            maxSum+=arr[i];
        }
        int currentSum=maxSum;
        int startIndex=0;
        for (int i = k; i <arr.length ; i++) {
            currentSum+=arr[i]-arr[i-k];
            if(currentSum>maxSum){
                maxSum=currentSum;
                startIndex=i-k+1;
            }
        }
        int [] max=new int[k];
        for (int i = 0; i <k ; i++) {
            max[i]=arr[startIndex+i];
        }
        return max;
    }
    // max profit
    static int solve(int[] prices){
        int left=0;int right=0;
        int maxP=0;
        int profit=0;
        while(right<prices.length){
            if(prices[left]<prices[right]){
                profit=prices[right]-prices[left];
                maxP=Math.max(maxP,profit);
                right++;
            }else{
                left=right;
                right++;
            }
        }
        return maxP;
    }

    //unique array
}
