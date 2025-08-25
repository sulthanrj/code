package karm;

public class SingletonClient {
    public static void main(String[] args) {
        //Singleton obj =new Singleton(); --> doesn't allow us to create an onj because constructor is declared as private.
        //--> singleton is created with help of get function 

        Singleton obj =Singleton.getInstance();

    }
}
