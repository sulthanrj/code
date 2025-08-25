package shradha;
class shape{
    String color;
    public void draw(){
        System.out.println("im parent");
    }
}
class triangle extends shape{
    public void draw(){
        System.out.println("im child");
    }


}

public class inheritance {
    public static void main(String[] args) {
        triangle t1= new triangle();
        //it does not have a shape property, it won't show it is created and inherited from the super class
        t1.color="blue";
        shape s1=new shape();
        s1.draw();
        t1.draw();
    }
}
