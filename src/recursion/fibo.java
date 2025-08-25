package recursion;

public class fibo {
    public static void main(String[] args) {
        int res=print(7);
        System.out.println(res);
    }
    static int print(int n){
        if(n<=1){
            return n;
        }
        return print(n-1)+print(n-2);

    }
}
