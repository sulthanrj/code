package Sorting;

import java.util.Arrays;

public class selctionSort {
    public static void main(String[] args) {
        int[] arr={2,5,3,1,4};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void sort(int [] arr){
        for (int i = 0; i <arr.length ; i++) {
            int last=arr.length-1-i;
            int maxIndex=getMax(arr,0,last);
            swap(arr,maxIndex,last);

        }
    }

    static void swap(int[] arr,int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }
    static int getMax(int [] arr,int start,int last){
        int max=start;
        for (int i = 0; i <=last ; i++) {
            if(arr[i]>arr[max]){
                max=i;
            }

        }
        return max;

    }
}
