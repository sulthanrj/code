package recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class linear {
    public static void main(String[] args) {
        int[] arr={1,0,3,4,4,4,5};
        //System.out.println(find(arr,5,0));
        ArrayList<Integer> ans=ret(arr,4,0);
        System.out.println(ans);


        //System.out.println(res);
    }
    static boolean find(int[] arr, int target,int index){
        if(index==arr.length){
            return false;

        }


        if(arr[index]==target){
            return true;
        }
        return find(arr,target,index+1);

    }
  static   ArrayList<Integer> list=new ArrayList<>();

    static ArrayList<Integer> similar(int [] arr,int target,int index){



        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }

        return similar(arr,target,index+1);
    }
    static void similar1(int [] arr,int target,int index){



        if(index==arr.length){
            return ;
        }
        if(arr[index]==target){
            list.add(index);
        }

         similar(arr,target,index+1);
    }
    static ArrayList<Integer> ret(int [] arr,int target, int index){
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> ans=ret(arr,target,index+1);
        list.addAll(ans);

        return list;
    }
}
