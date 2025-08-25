package com.polymorphism;

public class Main {
    public static void main(String[] args) {
//        Shapes s= new Shapes();
//        Circle c= new Circle();
//        Triangle t= new Triangle();
//        Shapes sq= new Square();
//        Square s1= new Square();
       // c.display();  it will check whether the circle is having a method display if not it will the parent method
      // sq.display(); this will display the method in class square only while both have display method so
     //  sq.area();
       //sq.killer(); reference type shape doesn't have a killer method ,yet it is available only in the square the reference can access only the method in its body;
       //  sq.display();
        //sq.running();
       // Square s1= new Square();
       // s1.running();
        //Square s2= new Square();
        Square s1= new Square();
        s1.running();

    }
}
