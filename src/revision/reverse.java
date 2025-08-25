package revision;

public class reverse {
    public static void main(String[] args) {
        System.out.println(Reverse(123));

    }
    static int Reverse( int num){
        int temp=0;
        while(num>0){
            int rem=num%10;
            temp=temp*10+rem;
            num/=10;
        }
        return temp;
    }
}
