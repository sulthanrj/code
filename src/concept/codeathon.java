package concept;

import java.util.Arrays;

public class codeathon {
    public static void main(String[] args) {
        int[] arr={1,2,3,6,5};
        find(arr);
       // System.out.println(Arrays.toString(arr));

    }
    static void find(int [] arr){
        for (int i = 0; i <arr.length; i++) {
            int last=arr.length-1;
            int maxIndex=getMax(arr,i,last);

            swap(arr,i,maxIndex);
            System.out.println("Found ans for step "+(i+1)+Arrays.toString(arr));

        }
        System.out.println("final"+Arrays.toString(arr));
    }
    static int getMax(int [] arr,int start,int end){
        int max=start;

        for (int i = start; i<=end; i++) {
            if(arr[i]>arr[max]){
                max=i;
            }

        }
        return max;

    }
    static void swap(int[] arr,int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }
}
