package revision;

public class sumOfdigits {
    public static void main(String[] args) {
        System.out.println(sum(9870));
    }
    static int sum(int num){
        int sum=0;
        while(num>0){
            int rem=num%10;
            sum+=rem;
            num=num/10;
        }
        return sum;
    }
    // recursive approach


}
