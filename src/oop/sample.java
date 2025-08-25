package oop;

public class sample {

    public static void main(String[] args) {
        student[] students=new student[5];
        // intializing in the body
        //student kunal =new student();

        //kunal.roll=13;
        //kunal.name="kushwaha";
        //System.out.println(kunal.roll);
        // through constructor
        student kunal=new student();
        kunal.changeName("hero");
        kunal.greet();
        System.out.println(kunal.roll);



    }
    static class student{
        int roll;
        String name;
        void changeName(String newName){
            this.name=newName;

        }

        void greet(){
            System.out.println("hello"+this.name);
        }


        student(){
            this.roll=13;
            this.name="kushwaha";
        }
        student(int roll,String name){
            this.roll=roll;
            this.name=name;

        }


    }

}
