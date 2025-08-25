package Try;

public class Two{
    public static void main(String[] args) {
        One o= new One();
        One q= new One(3,45);
        System.out.println(o.age+" "+" "+q.age);
        System.out.println(o.sun());
        System.out.println(q.sun());
    }

}
