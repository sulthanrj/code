package recurssionPractice;

import java.util.ArrayList;

public class sort {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,1};
        find(arr,0,1);
        System.out.println(list);


    }
    static ArrayList<Integer> list =new ArrayList<Integer>();
    static void find(int[] arr,int index,int target){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target){
            list.add(index);
        }
        find(arr,index+1,target);
    }



}
