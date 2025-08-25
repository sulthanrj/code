package concept;

import java.util.HashSet;
import java.util.Set;

public class longestSubLength {
    public static void main(String[] args) {
        System.out.println(find("abcabcdbb"));

    }
    static int find(String s){
        int left=0,maxLength=0;
        Set<Character> map=new HashSet<>();
        for (int right = 0; right <s.length(); right++) {
            while(map.contains(s.charAt(right))){
                map.remove(s.charAt(left));
                        left++;
            }
            map.add(s.charAt(right));
            maxLength=Math.max(maxLength,right-left+1);
        }
        return maxLength;
    }
//    for finding longest substring
static String find2(String s){
    int left=0,maxLength=0,start=0;
    Set<Character> map=new HashSet<>();
    for (int right = 0; right <s.length(); right++) {
        while(map.contains(s.charAt(right))){
            map.remove(s.charAt(left));
            left++;
        }
        map.add(s.charAt(right));
        if(right+left-1>maxLength){
            maxLength=right+left-1;
            start=left;
        }
    }
    return s.substring(start,start+maxLength);
}

}
