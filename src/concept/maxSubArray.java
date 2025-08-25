package concept;

public class maxSubArray {
    public static void main(String[] args) {

    }
    static int[] find(int [] arr,int k){
      int maxSum=0,currentSum=0,start=0;
        for (int i = 0; i <k ; i++) {
            maxSum+=arr[i];
        }
        currentSum=maxSum;
        for (int i = k; i <arr.length; i++) {
            currentSum+=arr[i]-arr[i-k];
            if(currentSum>maxSum){
                maxSum=currentSum;
                start=i-k+1;
            }
        }
        int[] max=new int[k];
        for (int i = 0; i <k ; i++) {
            max[i]=arr[start+i];
        }
        return max;
    }
}
