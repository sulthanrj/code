package Sorting;

import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {
        int[] arr={4,2,3,4,4,1,6,9,8,7};
       int[] result=sort(arr);
        System.out.println(Arrays.toString(result));


    }
    static int [] sort(int[] arr){
        if(arr.length==1){
            return arr;
        }
        int mid=arr.length/2;
        int [] left=sort(Arrays.copyOfRange(arr,0,mid));
        int[] right=sort(Arrays.copyOfRange(arr,mid,arr.length));


        return merge(left,right);
    }
    static int[] merge(int[] first,int [] second){
        int[] res= new int [first.length+second.length];
        int k=0;
        int i=0;
        int j=0;
        while(i<first.length && j<second.length){
            if(first[i]<second[j]){
                res[k]=first[i];
                i++;

            }else{
                res[k]=second[j];
                j++;

            }
            k++;
        }
        while(i<first.length){
            res[k]=first[i];
            i++;
            k++;
        }
        while(j<second.length){
            res[k]=second[j];
            j++;
            k++;
        }
        return res;

    }
}
