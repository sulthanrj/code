package concept;

import java.util.Arrays;

public class prefixSum {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6};

//        Example:
//
//        Input: nums = [1, 2, 3, 4, 5, 6], i = 1, j = 3
//
//        Output: 9
//
//        Explanation:
//        Preprocess the array A to create a prefix sum array: P = [1, 3, 6, 10, 15, 21].
//
//        To find the sum between indices i and j, use the formula: P[j] - P[i-1].
        //kyuki ismme j tak ke toh already included hai and hamko bas i walle se peche ke haata dena hai bas simple.


        System.out.println(Arrays.toString(find(arr)));

    }
    static int[] find(int[] arr){

        for (int i = 1; i <arr.length ; i++) {
            arr[i]=arr[i]+arr[i-1];

        }
        return arr;
    }



}
