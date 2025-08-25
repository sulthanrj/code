package revision;

import java.util.Arrays;

public class Bubble {
    public static void main(String[] args) {
        int[] arr={1,3,4,2,5};
        sort(arr);
        System.out.println(Arrays.toString(arr));



    }
    static void sort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j <arr.length-i-1; j++) {
                if(arr[j]>arr[j-1]){
                    swap(arr,j,j+1);
                }
            }
        }
    }
    static void swap(int[] arr,int index1, int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }

}
