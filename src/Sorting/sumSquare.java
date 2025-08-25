package Sorting;

public class sumSquare {
    public static void main(String[] args) {
        boolean res=find(0,19,0);
        System.out.println(res);

    }
    static boolean find(int sumSquare,int num,int iterations){
        if(iterations>1000){
            return false;
        }

        if(sumSquare==1){
            return true;
        }
        while(num>0){
            int rem=num%10;
            sumSquare+=rem*rem;
            num/=10;
        }
       return  find(0,sumSquare,iterations+1);

    }
}
