package recurssionPractice;

public class skipString {
    public static void main(String[] args) {
        System.out.println(findRemove("yuyuuapphjduhhapple"));

    }
    static String find(String up){
        if(up.isEmpty()){
            return" ";
        }
        if(up.startsWith("apple")){
            return find(up.substring(5));
        }
        return up.charAt(0)+find(up.substring(1));
    }
    //remove app not apple

    public static String findRemove(String up) {
        if (up.isEmpty()) {
            return "";
        }
        if (up.startsWith("app") && !up.startsWith("apple")) {
            return findRemove(up.substring(3));
        }
        return up.charAt(0) + findRemove(up.substring(1));
    }
}
