package recurssionPractice;

import java.util.Arrays;

public class Examole {
    public static void main(String[] args) {
        int[] arr = {8,4,6,2,3};

        System.out.println(Arrays.toString(discount(arr , 0 ,1)));
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static int[] discount(int[] arr, int index1, int index2) {
        if(index1 == arr.length - 2){
            return arr ;
        }
        if(index2 == arr.length - 1){
            return discount(arr,index1 + 1 ,index1 + 2);
        }
        if (index2 > index1) {
            if (arr[index1] >= arr[index2]) {
                arr[index1] = arr[index1] - arr[index2];
                return discount(arr, index1 + 1, index1 + 2);
            }
        }

        return discount(arr,index1 ,index2 + 1);
    }
}
