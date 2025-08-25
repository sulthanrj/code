package Sorting;

import java.util.Arrays;

public class uniq {
    public static void main(String[] args) {
        int[]  arr={2,1,3,3,4,5,1,2,7};
        int newlen=find(arr);

        int[] result=Arrays.copyOf(arr,newlen) ;
        System.out.println(Arrays.toString(result));

    }
    static int find(int[] arr){
        Arrays.sort(arr);
        int uniqueIndex=0;
        for (int i = 1; i <arr.length ; i++) {
            if(arr[i]!=arr[uniqueIndex]){
                uniqueIndex++;
                arr[uniqueIndex]=arr[i];

            }

        }
        return uniqueIndex+1;

    }
}
