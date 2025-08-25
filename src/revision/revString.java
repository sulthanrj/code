package revision;

public class revString {
    public static void main(String [] args){
        System.out.println(display("abcd"));
    }
    static String display(String original){
       String  reversed="";
        for (int i = original.length()-1; i>=0 ; i--) {
            reversed+=original.charAt(i);
        }
        return reversed;
    }
}
