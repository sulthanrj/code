package revision;

public class fibo {
    public static void main(String[] args) {
      printing(8);
    }
    static void printing(int num){
        int first=0,second=1;
        for (int i = 0; i <num; i++) {
            System.out.print(first+" ");
            int next=first+second;
            first=second;
            second=next;
        }
    }
}
