package karm;

public class Main {
    public static void main(String[] args) {
        Box box= new Box();
        System.out.println(box.l+" "+box.h);

        BoxWeight b2= new BoxWeight();
        //System.out.println(b2.l+" "+b2.weight);--> here it prints parents default value for b2.l;
        // we know we have only weight in box weight to set parents variables we might be needing a constructor
        // there comes super key word;
        BoxWeight b3= new BoxWeight(2,3,4,5);
        System.out.println(b3.l+" "+b3.w+" "+b3.weight);
        // the child class can have access to the parent class and parent class cannot access the child class ;
        // Box b1= new BoxWeight();
        // and also we cannot have child type reference to parent obj;
        // because the parent doesn't even know about the weight below in sub class
        // like this BoxWeight b1= new Box(2,3,4);
        // one main thing if Box b1= new BoxWeight() then also b1.weight from subclass cannot be accessed because it actually reference type matters not the obj type;

    }

}
