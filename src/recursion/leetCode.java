package recursion;

public class leetCode {
    public static void main(String[] args) {
        System.out.println(find(45,0));

    }
    static int find(int n,int c){
        if(n==0){
            return c;
        }
        if(n%2==0){
            return find(n/2,c+1);

        }
        else{
            return find(n-1,c+1);
        }
    }
}
