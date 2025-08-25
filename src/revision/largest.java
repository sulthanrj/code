package revision;

public class largest {
    public static void main(String[] args) {
   int[] arr={1,2,3,4,5};
        System.out.println(findLargest(arr)+"   "+findSmallest(arr));
    }
    static int findLargest(int[] arr){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i <arr.length; i++) {
             if(arr[i]>max){
                 max=arr[i];
             }
        }
        return  max;
    }

    static int findSmallest(int[] arr){
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return  min;
    }

    static int findSecondLargest(int[] arr){
        int largest=Integer.MIN_VALUE;
        int secLargest=Integer.MIN_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]>largest){
                secLargest=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>secLargest){
                secLargest=arr[i];
            }
        }
        return secLargest;
    }
    static int findSecondSmallest(int[] arr){
        int smallest=Integer.MAX_VALUE;
        int secSmallest=Integer.MAX_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]<smallest){
                secSmallest=smallest;
                smallest=arr[i];
            }
            else if(arr[i]>smallest && arr[i]< secSmallest){
                secSmallest=arr[i];
            }
        }
        return secSmallest;
    }

    static int findSum(int [] arr){
        int sum=0;
        for (int i = 0; i <arr.length ; i++) {
            sum+=arr[i];
        }
        return sum;
    }
    // string palindrome check

    static boolean check(String str){
        int start=0;
        int end=str.length()-1;

        while(start<end){
            if(str.charAt(start)!=str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    static void upload(String s){
        String newest=s.replaceAll("[aeiouAEIOU]","");
    }

}
