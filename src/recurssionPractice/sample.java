package recurssionPractice;

import java.util.ArrayList;
import java.util.Arrays;

public class sample {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,4,5};
        ArrayList<Integer> list=new ArrayList<Integer>();

        System.out.println(find(arr,4,0));
    }
    static ArrayList<Integer> find(int [] arr, int target, int index, ArrayList<Integer> list){

        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
        return find(arr,target,index+1,list);

    }
    static ArrayList<Integer> find(int [] arr, int target, int index){
        ArrayList<Integer> list= new ArrayList<Integer>();

        if(index==arr.length){
            return list;
        }


        if(arr[index]==target){
            list.add(index);
        }
        list.addAll(find(arr,target,index+1));
        return list;

    }
}
