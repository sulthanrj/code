package revision;

public class prime {
    public static void main(String[] args) {
        System.out.println(isPrime(2));
    }
    static boolean isPrime(int num){
        for (int i = 2; i*i <=num; i++) {
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
}
