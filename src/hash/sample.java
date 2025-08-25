package hash;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class sample {
    public static void main(String[] args) {
//        String str="bannana";
//        HashMap< Character,Integer> map =new HashMap<>();
//        for(char ch : str.toCharArray()){
//            map.put(ch,map.getOrDefault(ch,0)+1);
//        }
//        System.out.println(map);
//        int[] arr={1,2,3,1,2,3,4,5,6,3,4,5,3,};
//        System.out.println(Arrays.toString(find(arr)));

        int[] arr={20,15,26,2,98,6};
        int[] ranks=findRank(arr);
    }
    static int[] findRank(int[] arr){
        HashMap<Integer,Integer> rankMap=findPosition(arr.clone());
        int [] result=new int[arr.length];
        for (int i = 0; i <arr.length; i++) {
            result[i]=rankMap.get(arr[i]);
        }
        return result;
    }
    static HashMap<Integer,Integer> findPosition(int[] arr){
        HashMap<Integer,Integer> rank =new HashMap<>();

        Arrays.sort(arr);
        for (int i = 0; i <arr.length; i++) {
            rank.put(arr[i],i+1);
        }
        return rank;

    }

    static int[] find(int[] arr){
        HashMap<Integer, Integer> map=new HashMap<>();
        int maxCount=0;
        int mostFrequent=arr[0];
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
            if(map.get(num)>maxCount){
                maxCount=map.get(num);
                mostFrequent=num;
            }
        }
        return new int[]{mostFrequent,maxCount};
    }
    // union of array distinct elements in both arrays
    static int[] find45(int[] arr1,int[] arr2){
        Set<Integer> map=new HashSet<>();
        for(int num : arr1){
            map.add(num);
        }
        for(int num: arr2){
            map.add(num);
        }
        int [] result=new int[map.size()];
        int i=0;
        for(int num: map){
            result[i++]=num;
        }
        return result;
    }
    // intersection of array the elements which are common in both and result should not have any duplicates
    static int[] find5(int[] arr1,int[] arr2){
        Set<Integer> map=new HashSet<>();
        Set<Integer> intersection=new HashSet<>();
        for(int num : arr1){
            map.add(num);
        }
        for(int num : arr2){
            if(map.contains(num)){
                intersection.add(num);
            }
        }
        int[] result=new int[intersection.size()];
        int index=0;
        for (int num : intersection){
            result[index++]=num;
        }
        return result;
    }
    static int[] find98(int[] arr1,int[] arr2){
        int[]temp=new int[Math.min(arr1.length,arr2.length)];
        int index=0;
        for (int i = 0; i <arr1.length ; i++) {
            for (int j = 0; j <arr2.length ; j++) {
                if(arr1[i]==arr2[j]){
                    boolean exist=false;
                    for (int k = 0; k <index; k++) {
                         if(temp[k]==arr1[i]){
                             exist=true;
                             break;
                         }
                    }
                    if(!exist){
                        temp[index++]=arr1[i];
                    }
                }
            }

        }
        return Arrays.copyOf(temp,index);
    }
}
