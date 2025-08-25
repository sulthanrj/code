package recurssionPractice;

public class skipChar {
    public static void main(String[] args) {
        System.out.println(removeVowels("baoiuerwnf"));

    }
    //passing through argument
    static void find (String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch=up.charAt(0);
        if(ch=='a'){
            find(p,up.substring(1));
        }
        find(p+ch,up.substring(1));


    }
    //passing via body
    static String find(String up){
        if(up.isEmpty()){
            return " ";
        }
        char ch=up.charAt(0);
        if(ch=='a'){
            return find(up.substring(1));
        }
        return ch+find(up.substring(1));
    }
    static String removeVowels(String up){
        if(up.isEmpty()){
            return" ";
        }
        char ch=up.charAt(0);
        if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            return removeVowels(up.substring(1));
        }
        return ch+removeVowels(up.substring(1));
    }
}
