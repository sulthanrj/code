package recurssionPractice;

import java.util.ArrayList;
import java.util.Arrays;

public class subSequence {
    public static void main(String[] args) {
        System.out.println(findList("","abc"));


    }
    // we can declare a static list , we can add in list when it hits the base condition
    // that's easy and passing in the arguments is also an east task.

    static  void  find(String p,String up){
        if(up.isEmpty()) {
            System.out.println(p);
            return ;
        }

        char ch=up.charAt(0);
        find(p+ch,up.substring(1));
        find(p,up.substring(1));


    }
    //list in the body
    static ArrayList<String>  findList(String p,String up){
        ArrayList<String> list=new ArrayList<>();
        if(up.isEmpty()) {
           list.add(p);
            return list;
        }

        char ch=up.charAt(0);
        ArrayList<String> left=findList(p+ch,up.substring(1));
        ArrayList<String> right=findList(p,up.substring(1));
        left.addAll(right);
        return left;
    }

}
