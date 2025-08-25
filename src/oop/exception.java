package oop;

public class exception {
    public static void main(String[] args) {
        int a=5;
        int b=0;

        try{
            divide(a,b);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("always will run");
        }
    }
    static int divide(int a,int b) throws ArithmeticException{
        if(b==0){
            throw new ArithmeticException("do not divide by zero");
        }
        return a/b;
    }  
}
