package karm;

public class BoxWeight extends Box{
    double weight;

    BoxWeight(){
        this.weight=-1;
    }

    BoxWeight(double l,double h, double w,double weight){
        super(l,w,h);// this will refer to the parent for setting the l,w,h;
        // used to initialize parents class variables

        this.weight=weight;
    }

    public BoxWeight(BoxWeight other) {
        super(other);
        this.weight=other.weight;
    }
    BoxWeight(double side ,double weight){
        super(side);
        this.weight=weight;
    }
}
