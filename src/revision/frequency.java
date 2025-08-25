package revision;

import java.util.HashMap;

public class frequency {
    public static void main(String[] args) {
      print("abbcba");
    }
    static void print(String str){
        HashMap <Character,Integer> map= new HashMap<>();
        for( char ch :str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch : map.keySet()){
            System.out.println(ch+""+map.get(ch));

        }
    }
    static void find(String s){
        HashMap<Character,Integer> list= new HashMap<>();
        for(char ch : s.toCharArray()){
            list.put(ch,list.getOrDefault(ch,0)+1);
        }
        for(char ch : list.keySet()){
            System.out.println(ch+""+list.get(ch));
        }
    }
}
