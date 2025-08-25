package Strings;

import java.util.Arrays;

public class sample {
    public static void main(String[] args) {
//        String one="regina";
//        String two=new StringBuilder(one).reverse().toString();
//        System.out.println(two);
//        System.out.println(check("rahul"));
//        System.out.println(Arrays.toString(check3("apple")));
        System.out.println(find("kawasaki"));
    }
    static String find(String p){
        char[] arr=p.toCharArray();
        int start=0,end=p.length()-1;
        while(start<end){
            char temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        return new String(arr);
    }
    // palindrome//if p==p.reverse then also we can check
    static boolean check(String p){
        char[] arr=p.toCharArray();
        int start=0,end=p.length()-1;
        while(start<end){
            if(arr[start]!=arr[end]) {

                return false;
            }
            start++;
            end--;

        }
        return true;
    }
    static boolean check2(String p){
        String two=new StringBuilder(p).reverse().toString();
        if(p.equals(two)){
            return true;
        }
        return false;
    }
    static int[] check3(String p){
        char [] arr=p.toCharArray();
        int counto=0,countC=0;
        for (int i = 0; i <p.length() ; i++) {
            if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u') {
                counto++;
            }else{
                countC++;
            }

        }
        return new int[]{counto,countC};
    }
    //anagram// sorting will also arrange the characters into lexical order
    static boolean check4(String one, String two){
        if(one.length()!=two.length()) return false;
        char[] arr1=one.toCharArray();
        char[] arr2=two.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1,arr2);
    }
    // remove duplicates in a given string



}
