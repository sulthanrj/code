package recursion;

public class countZeros {
    public static void main(String[] args) {
       // System.out.println(count(123090909,0));
        System.out.println(countIteration(120909009));

    }
    static int count(int n, int count ) {
        if(n==0){
            return count;
        }
        if(n%10==0){
           return count(n/10,count+1);
        }

        return count(n/10,count);


    }
    // iterative method passing arguments inside the body
    static int countIteration(int n){
        int count=0;
        while(n>0){
            if(n%10==0){
                count++;

            }
            n/=10;

        }
        return count;
    }


}
