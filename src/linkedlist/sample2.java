package linkedlist;

public class sample2 {
    public static void main(String[] args) {
        System.out.println(print(50));
    }
    static int print(int num){
        int count=0;
        for (int i = 2; i <num; i++) {
            if(isPrime(i)){
                System.out.println(i);
                count++;
            }
        }
        return count;
    }

    private static boolean isPrime(int i) {

        for (int j = 2; j <i; j++) {
            if(i%j==0) {
                return false;
            }
        }
        return true;
    }
}
