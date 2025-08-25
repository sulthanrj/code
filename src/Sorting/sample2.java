package Sorting;

import java.util.Arrays;

public class sample2 {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        int[]res=merge(arr);
        System.out.println(Arrays.toString(find78(200,540)));

    }
    static void bubble(int[] arr){
        for (int i = 0; i <arr.length; i++) {
            for (int j = 1; j <=arr.length-1-i ; j++) {
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }
            }
        }
    }
    static void selection(int [] arr){
        for (int i = 0; i <arr.length; i++) {
            int last=arr.length-1-i;
            int maxI=getMax(arr,0,last);
            swap(arr,last,maxI);
        }
    }
    static void insertion(int [] arr){
        for (int i = 0; i <=arr.length-2; i++) {
            for (int j = i+1; j>0; j--) {
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }
            }
        }
    }
    static void cycle(int[] arr){
        int i=0;;
        while(i<arr.length){
            int correct=arr[i]-1;
            if(arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }
            i++;
        }
    }
    static int[] merge(int[] arr){
        if(arr.length==1){
            return arr;
        }
       int mid=arr.length/2;
        int[] left=merge(Arrays.copyOfRange(arr,0,mid));
        int[] right=merge(Arrays.copyOfRange(arr,mid,arr.length));
        return sort(left,right);

    }
    static int[] sort(int[] first,int[] second){
        int[] ans=new int[first.length+second.length];
        int k=0;
        int i=0;
        int j=0;
        while(i<first.length && j<second.length){
            if(first[i]<second[j]){
                ans[k]=first[i];
                i++;
            }else{
                ans[k]=second[j];
                j++;
            }
            k++;
        }
        while(i<first.length){
            ans[k]=first[i];
            i++;
            k++;
        }
        while(j<second.length){
            ans[k]=second[j];
            j++;
            k++;
        }
        return ans;
    }
    static int getMax(int[] arr, int start,int end){
        int max=start;
        for (int i = start; i <=end; i++) {
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        return max;
    }
    static void swap(int [] arr, int index1, int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
        }
        static int[] find78(int total,int wheel){
            for (int i = 0; i <200; i++) {
                int k=total-i;
                if(2*i+k*4==wheel){
                    return new int[]{i,k};
                }
                //i++;
            }
            return new int[]{-1,-1};
        }

}
