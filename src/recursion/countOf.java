package recursion;

public class countOf {
    public static void main(String[] args) {
        System.out.println(measure(1));

    }
    static int measure(int n){
        int count =0;
        while(n>0){
            count++;
            n=n/10;

        }
        return count;
    }
}
