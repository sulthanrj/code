package NQT;

import java.util.HashSet;

public class Select {
    public static void main(String[] args) {
        int[] arr = {2,4,10,6};
        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            hs.add(arr[i]);
        }
        System.out.println(hs);
        int k = 0;
        for (int num : hs){
            k = num;
            break;
        }
        System.out.println(k);
        for(int num : hs){
            if(hs.contains(k)){
                k = k + 2;
            }else{
                System.out.println(k);
            }
        }
    }
}
