package recursion;

public class sumOfdigits {
    public static void main(String[] args) {
        //System.out.println(iteration(140));
        int n=1234;
        int digits=(int)Math.log10(n);
        //System.out.println(numRev(1234,digits));
        System.out.println(palindrome(12340));

    }
    static int sum(int n){
        if(n==0){
            return n;
        }
        return n%10+sum(n/10);
    }
    static int product(int n){
        if(n/10==0){
            return n;
        }
        return n%10*product(n/10);
    }
    static int numRev(int n,int digits){
        if(n==0){
            return n;
        }



        return (n%10)*(int)Math.pow(10,digits)+numRev(n/10,digits-1);
    }
    static boolean palindrome(int n){
        return n==numRev(1230,4);
    }
    static int iteration(int n){
        int res=0;
        while(n>0){
            int rem=n%10;
            res=res*10+rem;

            n/=10;

        }
        return res;
    }

    static int measure(int n) {
        if(n==0){
            return 0;
        }

        return 1+measure(n/10);

    }
}
