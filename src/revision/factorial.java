package revision;

public class factorial {
    public static void main(String[] args) {
        System.out.println(find(5));
    }
    static int find(int num){
        if(num==0){
            return 1;
        }
        return num*find(num-1);
    }
    // iterative approach
    static int find2(int num){
        int res=1;
        for (int i = num; i >0 ; i--) {
            res*=i;
        }
        return res;
    }
}
