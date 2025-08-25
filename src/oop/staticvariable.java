package oop;

public class staticvariable {

    static int a=4;
    static int b;
    // will only run once
    static{
        //here we can do initialization.
        System.out.println("i can excute directly");
        b=4*a;
    }

    public static void main(String[] args) {
        staticvariable obj=new staticvariable();
        System.out.println(staticvariable.a+" "+staticvariable.b);
    }
}
