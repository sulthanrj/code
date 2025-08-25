package shradha;
 abstract class animal{
     abstract void walk();
 }
class horse extends animal{
    public void walk(){
        System.out.println("walk  on 4");
    }
}

public class abstraction {
    public static void main(String[] args) {
        horse h1= new horse();
        h1.walk();

    }
}
